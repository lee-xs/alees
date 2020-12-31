package cn.aleestar.service.impl;

import cn.aleestar.dto.CacheConst;
import cn.aleestar.dto.Response;
import cn.aleestar.entity.*;
import cn.aleestar.enums.PostsStatus;
import cn.aleestar.enums.ResponseEnum;
import cn.aleestar.mapper.PostsMapper;
import cn.aleestar.service.IPostsService;
import cn.aleestar.utils.HtmlTagFiltrationUtils;
import cn.aleestar.utils.SnowFlakeUtils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PostsService extends ServiceImpl<PostsMapper, Posts> implements IPostsService {

    @Value("${site.name}")
    private String siteName;
    @Value("${site.url}")
    private String siteUrl;
    @Autowired
    private PostsMapper postsMapper;
    @Autowired
    private EmailService emailService;
    @Autowired
    private ClassifyService classifyService;
    @Autowired
    private PostsClassifyService postsClassifyService;
    @Autowired
    private TagService tagService;
    @Autowired
    private PostsTagService postsTagService;

    @Override
    @CacheEvict(value = {CacheConst.ARTICLE_NAME, CacheConst.ARTICLE_LIST, CacheConst.ARTICLE_COUNT}, allEntries = true, beforeInvocation = true)
    public Response insert(Posts posts) {
        //过滤MD格式文章内容 - 设置摘要
        String summary = HtmlTagFiltrationUtils.filterHtmlTag(posts.getHtml());
        StringBuffer sb = new StringBuffer(summary);
        posts.setCharecter(summary.length());
        posts.setSummary(sb.substring(0, sb.length() > 100? 100 : sb.length()));
        Date now = new Date();
        posts.setCreateTime(now);
        posts.setEditTime(now);
        posts.setId(String.valueOf(SnowFlakeUtils.nextId()));
        if(PostsStatus.PUBLISHED.status.equals(posts.getStatus())){
            posts.setPublishTime(now);
        }

        postsMapper.insert(posts);
            //给订阅者发送邮件通知文章发布
            //查询所有的订阅者的邮箱
            //String[] toForm = userService.findEmailArrBySubscribe();
            //给订阅者发送邮件
            //emailService.sendHtmlMail(toForm, siteName, siteUrl + posts.getId() + ".html",  posts.getTitle());

//            if(setCategoryRef(articleId, article.getCategory()) && setTagRef(articleId, article.getTag())){
//                return Response.info(ResponseEnum.OK);
//            }

        //设置文章与分类的关联关系
        setPostsClassifyRef(posts);
        //设置文章与标签的关联关系
        setPostsTagRef(posts);
        return Response.ok();
    }

    @Override
    @CacheEvict(value = {CacheConst.ARTICLE_NAME, CacheConst.ARTICLE_LIST, CacheConst.ARTICLE_COUNT}, allEntries = true, beforeInvocation = true)
    public Response delete(List<String> ids) {
        if(ObjectUtils.isEmpty(ids)){
            return Response.info(ResponseEnum.PARAMETER_ERROR);
        }

        ids.forEach(postsId -> {
            //删除文章
            postsMapper.deleteById(postsId);
            //删除文章的分类关联
            delPostsClassifyRef(postsId);
            //删除文章的标签关联
            delPostsTagRef(postsId);
        });
        return Response.ok();
    }

    @Override
    @CacheEvict(value = {CacheConst.ARTICLE_NAME, CacheConst.ARTICLE_LIST, CacheConst.LINKS}, allEntries = true, beforeInvocation = true)
    public Response update(Posts posts) {
        //原文章数据
        Posts postsTmp = postsMapper.selectById(posts.getId());
        findClassifyTag(postsTmp);

        //过滤MD格式文章内容 - 设置摘要
        String summary = HtmlTagFiltrationUtils.filterHtmlTag(posts.getHtml());
        StringBuffer sb = new StringBuffer(summary);
        Date now = new Date();
        posts.setCharecter(summary.length());
        posts.setSummary(sb.substring(0, sb.length() > 100? 100 : sb.length()));
        posts.setEditTime(now);

        if(PostsStatus.PUBLISHED.status.equals(posts.getStatus())){
            posts.setPublishTime(now);
        }

        //更新分类关联
        if(!postsTmp.getClassify().equals(posts.getClassify())){
            delPostsClassifyRef(posts.getId());
            setPostsClassifyRef(posts);
        }

        //更新标签关联
        if(Arrays.equals(postsTmp.getTag(), posts.getTag())){
            delPostsTagRef(posts.getId());
            setPostsTagRef(posts);
        }

        postsMapper.updateById(posts);
        return Response.ok();
    }

    /**==============================关联关系处理==============================**/

    //设置文章与分类的关联关系
    private void setPostsClassifyRef(Posts posts) {
        Classify classify = classifyService.getOne(new LambdaQueryWrapper<Classify>().eq(Classify::getName, posts.getClassify()));
        //新增文章，分类关联信息
        PostsClassify postsClassify = new PostsClassify(String.valueOf(SnowFlakeUtils.nextId()), posts.getId(), classify.getId());
        postsClassifyService.save(postsClassify);
        //分类下的文章数量+1
        classify.setCount(classify.getCount() + 1);
        classifyService.updateById(classify);
    }

    //设置文章与标签的关联关系
    private void setPostsTagRef(Posts posts) {
        //判断是否添加有标签
        String[] tagArr = posts.getTag();
        if(ObjectUtils.isEmpty(tagArr)){
            return;
        }

        for (String tagName : tagArr) {
            Tag tag = tagService.getOne(new LambdaQueryWrapper<Tag>().eq(Tag::getName, tagName));
            //判断标签是否存在，存在的话文章数量+1
            if(ObjectUtils.isNotEmpty(tag)){
                tag.setCount(tag.getCount() + 1);
                tagService.updateById(tag);
            }else{
                //新增标签
                tag = new Tag(String.valueOf(SnowFlakeUtils.nextId()), tagName, 1);
                tagService.save(tag);
            }
        }
    }

    //删除文章的分类关联
    private void delPostsClassifyRef(String postsId) {
        PostsClassify postsClassify = postsClassifyService.getOne(new LambdaQueryWrapper<PostsClassify>().eq(PostsClassify::getPostsId, postsId));
        //分类信息
        Classify classify = classifyService.getById(postsClassify.getClassifyId());
        //删除文章-分类表的关联
        postsClassifyService.removeById(postsClassify.getId());
        //减少该分类下的文章数量
        classify.setCount(classify.getCount() - 1);
        classifyService.updateById(classify);
    }

    //删除文章的标签关联
    private void delPostsTagRef(String postsId) {
        List<PostsTag> postsTagList = postsTagService.list(new LambdaQueryWrapper<PostsTag>().eq(PostsTag::getPostsId, postsId));

        if(ObjectUtils.isNotEmpty(postsTagList)){
            postsTagList.forEach(postsTag -> {
                //删除文章标签表的关联
                postsTagService.removeById(postsTag.getId());
                //减少该标签下的文章数量
                LambdaUpdateWrapper<Tag> lambdaUpdateWrapper = new LambdaUpdateWrapper<>();
                lambdaUpdateWrapper.setSql("count = count - 1");
                lambdaUpdateWrapper.eq(Tag::getId, postsTag.getTagId());
                tagService.update(lambdaUpdateWrapper);
            });
        }
    }

    //设置文章的分类信息 和 标签数组信息
    public void findClassifyTag(Posts posts){
        //设置分类信息
        PostsClassify postsClassify = postsClassifyService.getOne(new LambdaQueryWrapper<PostsClassify>().eq(PostsClassify::getPostsId, posts.getId()));
        Classify classify = classifyService.getById(postsClassify.getClassifyId());
        posts.setClassify(classify.getName());
        //设置标签信息
        List<PostsTag> postsTagList = postsTagService.list(new LambdaQueryWrapper<PostsTag>().eq(PostsTag::getPostsId, posts.getId()));
        if(ObjectUtils.isNotEmpty(postsTagList)){
            List<String> tagIds = postsTagList.stream().map(PostsTag::getTagId).collect(Collectors.toList());
            List<Tag> tagList = (List<Tag>) tagService.listByIds(tagIds);
            String[] tagNameArr = tagList.stream().map(Tag::getName).collect(Collectors.toList()).toArray(new String[tagList.size()]);
            posts.setTag(tagNameArr);
        }
    }

}
