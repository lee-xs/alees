package cn.aleestar.web.admin;

import cn.aleestar.dto.CacheConst;
import cn.aleestar.dto.Response;
import cn.aleestar.entity.Slide;
import cn.aleestar.service.impl.SlideService;
import cn.aleestar.web.BaseController;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import io.swagger.annotations.ApiOperation;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RequestMapping("/admin/slide")
@RestController
public class SlideController extends BaseController {

    @Autowired
    private SlideService slideService;

    @ApiOperation("新增幻灯片")
    @CacheEvict(value = CacheConst.SLIDE, allEntries = true, beforeInvocation = true)
    @RequiresPermissions("slide:insert")
    @PostMapping("/i")
    public Response insert(@RequestBody Slide slide){
        QueryWrapper<Slide> queryWrapper = new QueryWrapper<>();
        queryWrapper.select("MAX(sort) + 1 AS maxNum");
        Map<String, Object> map = slideService.getMap(queryWrapper);
        slide.setSort(Integer.parseInt(String.valueOf(map.get("maxNum"))));
        slideService.save(slide);
        return Response.ok();
    }

    @ApiOperation("删除幻灯片")
    @CacheEvict(value = CacheConst.SLIDE, allEntries = true, beforeInvocation = true)
    @RequiresPermissions("slide:delete")
    @DeleteMapping("/d/{id}")
    public Response delete(@PathVariable String id){
        slideService.removeById(id);
        return Response.ok();
    }

    @ApiOperation("更新幻灯片")
    @CacheEvict(value = CacheConst.SLIDE, allEntries = true, beforeInvocation = true)
    @RequiresPermissions("slide:update")
    @PutMapping("/u")
    public Response update(@RequestBody Slide slide){
        slideService.updateById(slide);
        return Response.ok();
    }

    @ApiOperation("幻灯片排序上升")
    @RequiresPermissions("slide:update")
    @PutMapping("/u/sort/up")
    public Response updateSortUp(@RequestBody Slide slide){
        return slideService.updateSortUp(slide);
    }

    @ApiOperation("幻灯片排序下降")
    @RequiresPermissions("slide:update")
    @PutMapping("/u/sort/next")
    public Response updateSortNext(@RequestBody Slide slide){
        return slideService.updateSortNext(slide);
    }

}
