package cn.aleestar.web.admin;

import cn.aleestar.dto.Response;
import cn.aleestar.entity.Tag;
import cn.aleestar.enums.ResponseEnum;
import cn.aleestar.service.impl.TagService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/tag")
public class TagController {

    @Autowired
    private TagService tagService;

    @PostMapping
    public Response save(@RequestParam("name") String name){
        return tagService.save(name);
    }

    @DeleteMapping
    public Response delete(@RequestBody Integer... ids){
        return tagService.delete(ids);
    }


    @PutMapping
    public Response update(@RequestBody Tag tag){
        return tagService.update(tag);
    }


}
