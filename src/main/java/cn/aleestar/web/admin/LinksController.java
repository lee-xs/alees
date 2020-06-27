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


    @PostMapping("/add")
    public Response add(@RequestBody Links links){
        return linksService.add(links);
    }

    @PutMapping("/sort/up/{id}/{sort}")
    public Response updateSortUp(@PathVariable("id") Integer id, @PathVariable("sort") Integer sort){
        return linksService.updateSortUp(id, sort);
    }

    @PutMapping("/sort/next/{id}/{sort}")
    public Response updateSortNext(@PathVariable("id") Integer id, @PathVariable("sort") Integer sort){
        return linksService.updateSortNext(id, sort);
    }

}
