package cn.aleestar.web.front;

import cn.aleestar.dto.CacheConst;
import cn.aleestar.dto.Response;
import cn.aleestar.entity.Posts;
import cn.aleestar.entity.Record;
import cn.aleestar.entity.User;
import cn.aleestar.enums.PostsStatus;
import cn.aleestar.enums.ResponseEnum;
import cn.aleestar.intefaces.LogsRecord;
import cn.aleestar.mapper.PostsMapper;
import cn.aleestar.service.impl.LogService;
import cn.aleestar.service.impl.PostsService;
import cn.aleestar.service.impl.RecordService;
import cn.aleestar.service.impl.UserService;
import cn.aleestar.utils.RedisUtils;
import cn.aleestar.utils.SnowFlakeUtils;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/posts")
public class FrontPostsController {

    @Autowired
    private PostsMapper postsMapper;
    @Autowired
    private PostsService postsService;
    @Autowired
    private UserService userService;
    @Autowired
    private RecordService recordService;
    @Autowired
    private RedisUtils redisUtils;
    @Autowired
    private LogService logService;

    @ApiOperation("分页查询文章列表")
    @Cacheable(value = CacheConst.ARTICLE_LIST, key = "'page_pageCode_' + #pageCode + '_pageSize_' + #pageSize + '_status_' + #status")
    @GetMapping("/s/page")
    public Response page(@RequestParam(value = "pageCode", required = false, defaultValue = "1") Integer pageCode,
                         @RequestParam(value = "pageSize", required = true) Integer pageSize,
                         @RequestParam("status") String status){
        QueryWrapper<Posts> queryWrapper = new QueryWrapper<>();
        if(PostsStatus.PUBLISHED.status.equals(status)){
            queryWrapper.eq("status", PostsStatus.PUBLISHED.status);
            queryWrapper.orderByDesc("is_top", "publish_time");
        }else{
            queryWrapper.eq("status", status);
            queryWrapper.orderByDesc("create_time");
        }
        Page<Posts> page = new Page(pageCode, pageSize);
        IPage<Posts> pageList = postsService.page(page, queryWrapper);
        pageList.getRecords().forEach(posts -> {
            postsService.findClassifyTag(posts);
        });
        return Response.ok(pageList);
    }

    @ApiOperation("文章信息查询")
    @GetMapping("/s/{id}")
    public Response select(@PathVariable String id){
        Map<String, Posts> map = new HashMap<>();
        Posts posts = postsService.getById(id);
        if(ObjectUtils.isEmpty(posts)){
            return Response.info(ResponseEnum.CONTENT_NOT_EXISTS);
        }
        postsService.findClassifyTag(posts);
        map.put("posts", posts);
        map.put("previous", postsMapper.findPrevious(posts.getId()));
        map.put("next", postsMapper.findNext(posts.getId()));
        return Response.ok(map);
    }

    @ApiOperation("增加文章的访问量")
    @PostMapping("/i/views/{id}/{title}/{ip}")
    public Response addViews(@PathVariable("id") String id, @PathVariable("title") String title, @PathVariable("ip") String ip){
        User user = userService.findByIp(ip);

        //增加查看记录
        LambdaQueryWrapper<Record> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(Record::getPostsId, id);
        lambdaQueryWrapper.eq(Record::getUserId, user.getId());
        if(recordService.count(lambdaQueryWrapper) <= 0){
            Record record = new Record();
            record.setId(String.valueOf(SnowFlakeUtils.nextId()));
            record.setPostsId(id);
            record.setUserId(user.getId());
            recordService.save(record);

            //增加文章访问量
            LambdaUpdateWrapper<Posts> lambdaUpdateWrapper = new LambdaUpdateWrapper<>();
            lambdaUpdateWrapper.setSql("views = (views + 1)");
            lambdaUpdateWrapper.eq(Posts::getId, id);
            postsService.update(lambdaUpdateWrapper);
            //清除文章缓存 文章列表缓存
            redisUtils.delete("article*");
        }

        //记录查看文章日志记录
        logService.insert(LogsRecord.ARTICLE, title, ip);
        return Response.info(ResponseEnum.OK);
    }

    @ApiOperation("增加文章的点赞量")
    @PutMapping("/i/likes/{id}/{ip}")
    public Response addLikes(@PathVariable("id") String id, @PathVariable("ip") String ip){
        User user = userService.findByIp(ip);
        //查询是否已经点赞过
        LambdaQueryWrapper<Record> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(Record::getPostsId, id);
        lambdaQueryWrapper.eq(Record::getUserId, user.getId());
        Record record = recordService.getOne(lambdaQueryWrapper);
        if(ObjectUtils.isNotEmpty(record) && record.getPraised() == 1){
            return Response.info(ResponseEnum.LIKE_ERR);
        }

        record.setPraised(1);
        recordService.updateById(record);

        //文章点赞冗余字段更新
        LambdaUpdateWrapper<Posts> lambdaUpdateWrapper = new LambdaUpdateWrapper<>();
        lambdaUpdateWrapper.setSql("likes = (likes + 1)");
        lambdaUpdateWrapper.eq(Posts::getId, id);
        postsService.update(lambdaUpdateWrapper);
        //清除文章缓存 文章列表缓存
        redisUtils.delete("article*");

        //记录点赞日志
        logService.insert(LogsRecord.LIKE, postsMapper.selectById(id).getTitle(), ip);
        return Response.info(ResponseEnum.LIKE_OK);
    }

    @ApiOperation("更新文章评论量")
    @CacheEvict(value = {CacheConst.ARTICLE_NAME, CacheConst.ARTICLE_LIST}, allEntries = true, beforeInvocation = true)
    @PutMapping("/u/comments/{id}")
    public void addComments(@PathVariable("id") String id){
        LambdaUpdateWrapper<Posts> lambdaUpdateWrapper = new LambdaUpdateWrapper<>();
        lambdaUpdateWrapper.setSql("comments = (comments + 1)");
        lambdaUpdateWrapper.eq(Posts::getId, id);
        postsService.update(lambdaUpdateWrapper);
    }

    @ApiOperation("根据分类查询文章分页列表")
    @Cacheable(value = CacheConst.ARTICLE_LIST, key = "'page_category_name=' + #name + ',pageCode='+#pageCode+',pageSize='+#pageSize")
    @GetMapping("/s/classify")
    public Response findPageByClassify(@RequestParam(value = "pageCode", required = false, defaultValue = "1") Integer pageCode,
                                       @RequestParam(value = "pageSize", required = true) Integer pageSize,
                                       @RequestParam("name") String name){
        Page<Posts> page = new Page(pageCode, pageSize);
        page.setRecords(postsMapper.findPageByClassify(name, page));
        page.getRecords().forEach(posts -> {
            postsService.findClassifyTag(posts);
        });
        return Response.ok(page);
    }

    @ApiOperation("根据标签查询文章分页列表")
    @Cacheable(value = CacheConst.ARTICLE_LIST, key = "'page_tag_name=' + #name + ',pageCode='+#pageCode+',pageSize='+#pageSize")
    @GetMapping("/s/tag")
    public Response findPageByTag(@RequestParam(value = "pageCode", required = false, defaultValue = "1") Integer pageCode,
                                  @RequestParam(value = "pageSize", required = true) Integer pageSize,
                                  @RequestParam("name") String name){
        Page<Posts> page = new Page(pageCode, pageSize);
        page.setRecords(postsMapper.findPageByTag(name, page));
        page.getRecords().forEach(posts -> {
            postsService.findClassifyTag(posts);
        });
        return Response.ok(page);
    }

    @ApiOperation("热门文章")
    @Cacheable(value = CacheConst.HOT_ARTICLE_LIST)
    @GetMapping("/s/hot")
    public Response hot(){
        QueryWrapper<Posts> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("status", "1");
        queryWrapper.orderByAsc("views", "likes", "publish_time", "comments");
        queryWrapper.last("limit 5");
        return Response.ok(postsService.list(queryWrapper));
    }

    @ApiOperation("随机文章")
    @Cacheable(value = CacheConst.ARTICLE_RAND)
    @GetMapping("/s/rand")
    public Response rand(){
        List<Posts> postsList = postsService.list(new LambdaQueryWrapper<Posts>().eq(Posts::getStatus, "1"));
        List<Posts> result = new ArrayList<>();
        if(ObjectUtils.isNotEmpty(postsList)){
            int len = postsList.size() >= 5? 5 : postsList.size();
            for(int i = 0; i < len; i++){
                int index = (int)Math.floor(Math.random()*postsList.size());
                result.add(postsList.get(index));
                postsList.remove(index);
            }
        }
        return Response.ok(result);
    }

    @ApiOperation("搜索文章")
    @GetMapping("/s/search")
    public Response search(@RequestParam(value = "pageCode", required = false, defaultValue = "1") Integer pageCode,
                           @RequestParam(value = "pageSize", required = true) Integer pageSize,
                           @RequestParam("search") String search){
        Page<Posts> page = new Page(pageCode, pageSize);
        QueryWrapper<Posts> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("status", "1");
        queryWrapper.apply("(title LIKE concat('%', {0},'%') OR content LIKE concat('%', {0},'%'))", search);
        queryWrapper.orderByDesc("publish_time");
        IPage<Posts> pageList = postsService.page(page, queryWrapper);
        pageList.getRecords().forEach(posts -> {
            postsService.findClassifyTag(posts);
        });
        return Response.ok(pageList);
    }

    @ApiOperation("文章归档")
    @Cacheable(value = CacheConst.ARTICLE_LIST, key = "'archives'")
    @GetMapping("/s/archives")
    public Response archives(){
        List<Map<String, Object>> archivesList = new ArrayList<>();
        //查询所有年月
        List<String> dateList = postsMapper.dateList();
        for(String time : dateList){
            Map<String, Object> map = new HashMap<>();
            map.put("time", time);
            map.put("postsList", postsMapper.findByDate(time));
            archivesList.add(map);
        }
        return Response.ok(archivesList);
    }


}
