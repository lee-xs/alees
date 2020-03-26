package cn.aleestar.web.front;

import cn.aleestar.dto.Response;
import cn.aleestar.entity.Site;
import cn.aleestar.enums.ResponseEnum;
import cn.aleestar.service.impl.ArticleService;
import cn.aleestar.service.impl.LogService;
import cn.aleestar.service.impl.SiteService;
import cn.aleestar.service.impl.UserService;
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
    private LogService logService;

    @Autowired
    private UserService userService;

    @Autowired
    private SiteService siteService;

    @GetMapping
    public Response site(){
        Site site = siteService.siteInfo();
        site.setAdmin(null);
        JSONObject o = new JSONObject();
        o.put("articleCount",  articleService.findCount());//文章总量
        o.put("visitCount", logService.findCount());//访问总量
        o.put("userCount", userService.findCount());//访问者总量
        o.put("site", site);
        return Response.info(ResponseEnum.OK, o);
    }


    @GetMapping("/info")
    public Response siteInfo(){
        return Response.info(ResponseEnum.OK, siteService.siteInfo());
    }

}
