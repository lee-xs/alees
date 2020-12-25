package cn.aleestar.web.front;

import cn.aleestar.dto.Response;
import cn.aleestar.enums.ResponseEnum;
import cn.aleestar.service.impl.*;
import com.alibaba.fastjson.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/site")
@RestController
public class FrontSiteController {

    @Autowired
    private ArticleService articleService;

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

    @GetMapping
    public Response site(){
        JSONObject o = siteService.siteInfo();
        o.put("articleCount",  articleService.findCount());//文章总量
        o.put("commentsCount",  articleService.findCommentsCount());//文章总量
        o.put("linksCount", linksService.findCount());//友链总量
        o.put("visitCount", recordService.findCount() + logService.findCount());//访问总量
        o.put("userCount", userService.findCount());//访问者总量
        //o.remove("admin");
        return Response.info(ResponseEnum.OK, o);
    }


    @GetMapping("/info")
    public Response siteInfo(){
        return Response.info(ResponseEnum.OK, siteService.siteInfo());
    }

}
