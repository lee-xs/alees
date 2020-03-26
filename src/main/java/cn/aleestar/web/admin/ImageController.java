package cn.aleestar.web.admin;

import cn.aleestar.dto.Response;
import cn.aleestar.service.impl.ImageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/image")
public class ImageController {

    @Autowired
    private ImageService imageService;

    @DeleteMapping("/{id}")
    public Response delete(@PathVariable Integer id){
        return imageService.delete(id);
    }

    @GetMapping("/all")
    public Response all(){
        return imageService.findAll();
    }

    @GetMapping("/page")
    public Response page(
            @RequestParam(value = "pageCode", required = false, defaultValue = "1") Integer pageCode,
            @RequestParam(value = "pageSize", required = true) Integer pageSize){
         return imageService.findPage(pageCode, pageSize);
    }

}
