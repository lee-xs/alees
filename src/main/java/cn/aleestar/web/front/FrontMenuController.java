package cn.aleestar.web.front;

import cn.aleestar.dto.CacheConst;
import cn.aleestar.dto.Response;
import cn.aleestar.entity.Menu;
import cn.aleestar.service.impl.MenuService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import springfox.documentation.annotations.Cacheable;

@RestController
@RequestMapping("/menu")
public class FrontMenuController {

    @Autowired
    private MenuService menuService;

    @ApiOperation("菜单列表")
    @Cacheable(value = CacheConst.MENU)
    @GetMapping("/s/list")
    public Response list(){
        QueryWrapper<Menu> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("status", "1");
        queryWrapper.orderByAsc("sort");
        return Response.ok(menuService.list(queryWrapper)) ;
    }


    @ApiOperation("菜单分页列表")
    @GetMapping("/s/page")
    public Response page(@RequestParam(value = "pageCode", required = false, defaultValue = "1") Integer pageCode,
                         @RequestParam(value = "pageSize", required = true) Integer pageSize){
        Page<Menu> page = new Page(pageCode, pageSize);
        QueryWrapper<Menu> queryWrapper = new QueryWrapper<>();
        queryWrapper.orderByAsc("sort");
        return Response.ok(menuService.page(page, queryWrapper));
    }

}
