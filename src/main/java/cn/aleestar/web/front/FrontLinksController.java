package cn.aleestar.web.front;

import cn.aleestar.dto.CacheConst;
import cn.aleestar.dto.Response;
import cn.aleestar.entity.Links;
import cn.aleestar.enums.LinksStatus;
import cn.aleestar.enums.ResponseEnum;
import cn.aleestar.service.impl.LinksService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.Map;

@RequestMapping("/links")
@RestController
public class FrontLinksController {

    @Autowired
    private LinksService linksService;

    @ApiOperation("申请友情链接")
    @CacheEvict(value = {CacheConst.LINKS, CacheConst.LINKS_COUNT}, allEntries = true, beforeInvocation = true)
    @PostMapping("/i/apply")
    public Response apply(@RequestBody Links links){
        QueryWrapper<Links> queryWrapper = new QueryWrapper<>();
        queryWrapper.select("MAX(sort) + 1 AS maxNum");
        Map<String, Object> map = linksService.getMap(queryWrapper);
        links.setSort(Integer.parseInt(String.valueOf(map.get("maxNum"))));
        //设置友链的状态为待审核
        links.setStatus(LinksStatus.AUDIT.status);
        links.setCreated(new Date());
        linksService.save(links);
        return Response.ok();
    }

    @ApiOperation("友情链接列表")
    @Cacheable(value = CacheConst.LINKS)
    @GetMapping("/s/list")
    public Response list() {
        QueryWrapper<Links> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("status", "1");
        queryWrapper.orderByAsc("sort");
        return Response.ok(linksService.list(queryWrapper));
    }

    @ApiOperation("友情链接分页列表")
    @GetMapping("/s/page")
    public Response page(@RequestParam(value = "pageCode", required = false, defaultValue = "1") Integer pageCode,
                         @RequestParam(value = "pageSize", required = true) Integer pageSize){
        Page<Links> page = new Page(pageCode, pageSize);
        QueryWrapper<Links> queryWrapper = new QueryWrapper<>();
        queryWrapper.orderByAsc("sort");
        return Response.ok(linksService.page(page, queryWrapper));
    }

}
