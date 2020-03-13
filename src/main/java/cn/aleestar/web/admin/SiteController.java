package cn.aleestar.web.admin;

import cn.aleestar.dto.Response;
import cn.aleestar.entity.Site;
import cn.aleestar.enums.ResponseEnum;
import cn.aleestar.service.impl.SiteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/site")
public class SiteController {

    @Autowired
    private SiteService siteService;

    @GetMapping("/info")
    public Response siteInfo(){
        return Response.info(ResponseEnum.OK, siteService.siteInfo());
    }

    @PutMapping
    public Response updateInfo(@RequestBody Site site){
        return siteService.updateInfo(site);
    }


}
