package cn.aleestar.web.front;

import cn.aleestar.dto.Response;
import cn.aleestar.entity.Links;
import cn.aleestar.enums.ResponseEnum;
import cn.aleestar.service.impl.LinksService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/links")
@RestController
public class FrontLinksController {

    @Autowired
    private LinksService linksService;

    @PostMapping
    public Response save(@RequestBody Links links){
        return linksService.save(links);
    }

    @GetMapping
    public Response findAll(){
        return Response.info(ResponseEnum.OK, linksService.findAll());
    }

}
