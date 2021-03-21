package cn.alees.web.admin;

import cn.alees.dto.CacheConst;
import cn.alees.dto.Response;
import cn.alees.entity.Site;
import cn.alees.service.impl.SiteService;
import cn.alees.web.BaseController;
import io.swagger.annotations.ApiOperation;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/site")
public class SiteController extends BaseController {

    @Autowired
    private SiteService siteService;

    @ApiOperation("更新站点信息")
    @CacheEvict(value = CacheConst.SITE, allEntries = true, beforeInvocation = true)
    @RequiresPermissions("site:update")
    @PutMapping("/u")
    public Response updateInfo(@RequestBody Site site){
        siteService.updateById(site);
        return Response.ok();
    }


}
