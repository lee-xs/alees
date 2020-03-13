package cn.aleestar.web.front;

import cn.aleestar.dto.Response;
import cn.aleestar.enums.ResponseEnum;
import cn.aleestar.service.impl.TagService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/tag")
@RestController
public class FrontTagController {

    @Autowired
    private TagService tagService;

    @GetMapping("/all")
    public Response page(){
        return Response.info(ResponseEnum.OK, tagService.findAll());
    }

}
