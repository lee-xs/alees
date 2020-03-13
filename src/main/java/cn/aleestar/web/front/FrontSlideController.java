package cn.aleestar.web.front;

import cn.aleestar.dto.Response;
import cn.aleestar.enums.ResponseEnum;
import cn.aleestar.service.impl.SlideService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("slide")
@RestController
public class FrontSlideController {

    @Autowired
    private SlideService slideService;

    @GetMapping
    public Response findSlideAll(){
        return Response.info(ResponseEnum.OK, slideService.findSlideAll());
    }

}
