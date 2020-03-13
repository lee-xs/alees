package cn.aleestar.web.admin;

import cn.aleestar.dto.Response;
import cn.aleestar.service.impl.LinksService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RequestMapping("links")
@RestController
public class LinksController {

    @Autowired
    private LinksService linksService;

    @PutMapping("/{id}")
    public Response updateState(@PathVariable Integer id){
        return linksService.updateState(id);
    }

    @DeleteMapping
    public Response delete(@RequestBody Integer... ids){
        return linksService.delete(ids);
    }

}
