package cn.aleestar.web.admin;

import cn.aleestar.dto.Response;
import cn.aleestar.entity.Tag;
import cn.aleestar.service.impl.TagService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/tag")
public class TagController {

    @Autowired
    private TagService TagService;

    @PostMapping
    public Response save(@RequestParam("name") String name){
        return TagService.save(name);
    }

    @DeleteMapping
    public Response delete(@RequestBody Integer... ids){
        return TagService.delete(ids);
    }


    @PutMapping
    public Response update(@RequestBody Tag tag){
        return TagService.update(tag);
    }

    @GetMapping("/page")
    public Response page(){
        return null;
    }

}
