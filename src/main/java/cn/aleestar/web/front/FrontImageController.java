package cn.aleestar.web.front;

import cn.aleestar.dto.Response;
import cn.aleestar.entity.Image;
import cn.aleestar.service.impl.ImageService;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.annotations.ApiOperation;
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

    @ApiOperation("图片分页列表")
    @GetMapping("/s/page")
    public Response page(
            @RequestParam(value = "pageCode", required = false, defaultValue = "1") Integer pageCode,
            @RequestParam(value = "pageSize", required = true) Integer pageSize){
        Page<Image> page = new Page(pageCode, pageSize);
        return Response.ok(imageService.page(page));
    }

}
