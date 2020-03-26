package cn.aleestar.web.admin;

import cn.aleestar.dto.Response;
import cn.aleestar.entity.Menu;
import cn.aleestar.enums.ResponseEnum;
import cn.aleestar.service.impl.MenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/menu")
public class MenuController {

    @Autowired
    private MenuService menuService;

    @PostMapping
    public Response save(@RequestBody Menu menu){
        return menuService.save(menu);
    }

    @DeleteMapping("/{id}")
    public Response delete(@PathVariable Integer id){
        return menuService.delete(id);
    }


    @PutMapping
    public Response update(@RequestBody Menu menu){
        return menuService.update(menu);
    }

    @PutMapping("/state/{id}/{state}")
    public Response updateState(@PathVariable("id") Integer id, @PathVariable("state") Integer state){
        return menuService.updateState(id, state);
    }


    @GetMapping("/page")
    public Response page(@RequestParam(value = "pageCode", required = false, defaultValue = "1") Integer pageCode,
                         @RequestParam(value = "pageSize", required = true) Integer pageSize){
        return Response.info(ResponseEnum.OK, menuService.findPage(pageCode, pageSize));
    }

}
