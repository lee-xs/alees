package cn.aleestar.web.admin;

import cn.aleestar.dto.Response;
import cn.aleestar.entity.Links;
import cn.aleestar.enums.ResponseEnum;
import cn.aleestar.service.impl.LinksService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/admin/links")
@RestController
public class LinksController {

    @Autowired
    private LinksService linksService;

    @PutMapping("/state/{id}/{state}")
    public Response updateState(@PathVariable("id") Integer id, @PathVariable("state") Integer state){
        return linksService.updateState(id, state);
    }

    @PutMapping
    public Response update(@RequestBody Links links){
        return linksService.update(links);
    }

    @DeleteMapping
    public Response delete(@RequestBody Integer... ids){
        return linksService.delete(ids);
    }

    @GetMapping("/page")
    public Response page(@RequestParam(value = "pageCode", required = false, defaultValue = "1") Integer pageCode,
                         @RequestParam(value = "pageSize", required = true) Integer pageSize){
        return Response.info(ResponseEnum.OK, linksService.findPage(pageCode, pageSize));
    }

    @PostMapping("/add")
    public Response add(@RequestBody Links links){
        return linksService.add(links);
    }


}
