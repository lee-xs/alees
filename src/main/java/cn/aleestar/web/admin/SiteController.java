package cn.aleestar.web.admin;

import cn.aleestar.dto.CacheConst;
import cn.aleestar.dto.Response;
import cn.aleestar.entity.Site;
import cn.aleestar.service.impl.SiteService;
import cn.aleestar.web.BaseController;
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
