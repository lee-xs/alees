package cn.aleestar.web.admin;

import cn.aleestar.dto.CacheConst;
import cn.aleestar.dto.Response;
import cn.aleestar.entity.Links;
import cn.aleestar.entity.Slide;
import cn.aleestar.enums.ResponseEnum;
import cn.aleestar.service.impl.LinksService;
import cn.aleestar.web.BaseController;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import io.swagger.annotations.ApiOperation;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RequestMapping("/admin/links")
@RestController
public class LinksController extends BaseController {

    @Autowired
    private LinksService linksService;


    @ApiOperation("新增友情链接")
    @CacheEvict(value = {CacheConst.LINKS, CacheConst.LINKS_COUNT}, allEntries = true, beforeInvocation = true)
    @RequiresPermissions("links:insert")
    @PostMapping("/i")
    public Response insert(@RequestBody Links links){
        QueryWrapper<Links> queryWrapper = new QueryWrapper<>();
        queryWrapper.select("MAX(sort) + 1 AS maxNum");
        Map<String, Object> map = linksService.getMap(queryWrapper);
        links.setSort(Integer.parseInt(String.valueOf(map.get("maxNum"))));
        linksService.save(links);
        return Response.ok();
    }

    @ApiOperation("删除友情链接")
    @CacheEvict(value = {CacheConst.LINKS, CacheConst.LINKS_COUNT}, allEntries = true, beforeInvocation = true)
    @RequiresPermissions("links:delete")
    @DeleteMapping("/d")
    public Response delete(@RequestBody List<String> ids){
        linksService.removeByIds(ids);
        return Response.ok();
    }

    @ApiOperation("更新友情链接")
    @CacheEvict(value = CacheConst.LINKS, allEntries = true, beforeInvocation = true)
    @RequiresPermissions("links:update")
    @PutMapping("/u")
    public Response update(@RequestBody Links links){
        linksService.updateById(links);
        return Response.ok();
    }

    @ApiOperation("友情链接排序上升")
    @RequiresPermissions("links:update")
    @PutMapping("/u/sort/up")
    public Response updateSortUp(@RequestBody Links links){
        return linksService.updateSortUp(links);
    }

    @ApiOperation("友情链接排序下降")
    @RequiresPermissions("links:update")
    @PutMapping("/u/sort/next")
    public Response updateSortNext(@RequestBody Links links){
        return linksService.updateSortNext(links);
    }

}
