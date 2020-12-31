package cn.aleestar.web.front;

import cn.aleestar.dto.CacheConst;
import cn.aleestar.dto.Response;
import cn.aleestar.entity.Posts;
import cn.aleestar.entity.Site;
import cn.aleestar.entity.User;
import cn.aleestar.service.impl.*;
import cn.aleestar.utils.JwtUtils;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.Map;

@RequestMapping("/site")
@RestController
public class FrontSiteController {

    @Autowired
    private PostsService postsService;
    @Autowired
    private LinksService linksService;
    @Autowired
    private LogService logService;
    @Autowired
    private RecordService recordService;
    @Autowired
    private UserService userService;
    @Autowired
    private SiteService siteService;


    @Cacheable(value = CacheConst.SITE)
    @GetMapping("/s/siteInfo")
    public Response siteInfo(){
        User user = userService.getById("540972728883085321");
        user.setSalt(null);
        user.setPassword(null);

        Map<String, Object> result = new HashMap<>();
        result.put("linksCount", linksService.count());//友链总量
        result.put("visitCount", recordService.count() + logService.count());//访问总量
        result.put("userCount", userService.count());//访问者总量

        setInfo(user, result);
        return Response.ok(result);
    }

    @GetMapping("/s/info")
    public Response info(HttpServletRequest request){
        String token = request.getHeader("token");
        String username = JwtUtils.getUsername(token);
        User user = userService.findByUsername(username);
        user.setSalt(null);
        user.setPassword(null);

        Map<String, Object> result = new HashMap<>();
        setInfo(user, result);
        return Response.ok(result);
    }

    private void setInfo(User user, Map<String, Object> result){
        Integer postsNum = postsService.count(new QueryWrapper<Posts>().eq("status", "1"));
        QueryWrapper<Posts> queryWrapper = new QueryWrapper<Posts>();
        queryWrapper.select("SUM(comments) as commentsNum");
        queryWrapper.eq("status", "1");
        Map<String, Object> map = postsService.getMap(queryWrapper);
        String commentsNum = String.valueOf(map.get("commentsNum"));

        Site site = new Site();
        site = siteService.getById(site.getId());

        result.put("site", site); //站点信息
        result.put("user", user); //管理员信息
        result.put("postsCount",  postsNum);//文章总量
        result.put("commentsCount",  commentsNum);//文章评论总量
    }


}
