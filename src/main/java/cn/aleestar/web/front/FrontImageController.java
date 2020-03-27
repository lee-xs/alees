package cn.aleestar.web.front;

import cn.aleestar.dto.Response;
import cn.aleestar.service.impl.ImageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/image")
public class FrontImageController {

    @Autowired
    private ImageService imageService;

    @GetMapping("/page")
    public Response page(
            @RequestParam(value = "pageCode", required = false, defaultValue = "1") Integer pageCode,
            @RequestParam(value = "pageSize", required = true) Integer pageSize){
        return imageService.findPage(pageCode, pageSize);
    }
}
