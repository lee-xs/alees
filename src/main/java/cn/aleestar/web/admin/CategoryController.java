package cn.aleestar.web.admin;

import cn.aleestar.dto.Response;
import cn.aleestar.entity.Category;
import cn.aleestar.enums.ResponseEnum;
import cn.aleestar.service.impl.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/category")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @PostMapping
    public Response save(@RequestParam("name") String name){
        return categoryService.save(name);
    }

    @DeleteMapping
    public Response delete(@RequestBody Integer... ids){
        return categoryService.delete(ids);
    }


    @PutMapping
    public Response update(@RequestBody Category category){
        return categoryService.update(category);
    }

    @GetMapping("/page")
    public Response page(@RequestParam(value = "pageCode", required = false, defaultValue = "1") Integer pageCode,
                         @RequestParam(value = "pageSize", required = true) Integer pageSize){
        return Response.info(ResponseEnum.OK, categoryService.findPage(pageCode, pageSize));
    }

}
