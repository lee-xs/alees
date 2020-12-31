package cn.aleestar.web.admin;

import cn.aleestar.dto.CacheConst;
import cn.aleestar.dto.Response;
import cn.aleestar.entity.Menu;
import cn.aleestar.entity.Slide;
import cn.aleestar.service.impl.MenuService;
import cn.aleestar.web.BaseController;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import io.swagger.annotations.ApiOperation;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/admin/menu")
public class MenuController extends BaseController {

    @Autowired
    private MenuService menuService;

    @ApiOperation("新增菜单")
    @CacheEvict(value = CacheConst.MENU, allEntries = true, beforeInvocation = true)
    @RequiresPermissions("menu:insert")
    @PostMapping("/i")
    public Response insert(@RequestBody Menu menu){
        QueryWrapper<Menu> queryWrapper = new QueryWrapper<>();
        queryWrapper.select("MAX(sort) + 1 AS maxNum");
        Map<String, Object> map = menuService.getMap(queryWrapper);
        menu.setSort(Integer.parseInt(String.valueOf(map.get("maxNum"))));
        menuService.save(menu);
        return Response.ok();
    }

    @ApiOperation("删除菜单")
    @CacheEvict(value = CacheConst.MENU, allEntries = true, beforeInvocation = true)
    @RequiresPermissions("menu:delete")
    @DeleteMapping("/d/{id}")
    public Response delete(@PathVariable String id){
        menuService.removeById(id);
        return Response.ok();
    }


    @ApiOperation("更新菜单")
    @CacheEvict(value = CacheConst.MENU, allEntries = true, beforeInvocation = true)
    @RequiresPermissions("menu:update")
    @PutMapping("/u")
    public Response update(@RequestBody Menu menu){
        menuService.updateById(menu);
        return Response.ok();
    }

    @ApiOperation("菜单排序上升")
    @CacheEvict(value = CacheConst.MENU, allEntries = true, beforeInvocation = true)
    @RequiresPermissions("menu:update")
    @PutMapping("/u/sort/up")
    public Response updateSortUp(@RequestBody Menu menu){
        return menuService.updateSortUp(menu);
    }

    @ApiOperation("菜单排序下降")
    @CacheEvict(value = CacheConst.MENU, allEntries = true, beforeInvocation = true)
    @RequiresPermissions("menu:update")
    @PutMapping("/u/sort/next")
    public Response updateSortNext(@RequestBody Menu menu){
        return menuService.updateSortNext(menu);
    }

}
