package cn.aleestar.web.admin;

import cn.aleestar.dto.Response;
import cn.aleestar.entity.Slide;
import cn.aleestar.service.impl.SlideService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/admin/slide")
@RestController
public class SlideController {

    @Autowired
    private SlideService slideService;

    @PostMapping
    public Response save(@RequestBody Slide slide){
        return slideService.save(slide);
    }

    @DeleteMapping("/{id}")
    public Response delete(@PathVariable Integer id){
        return slideService.delete(id);
    }

    @PutMapping
    public Response update(@RequestBody Slide slide){
        //System.err.println(slide.toString());
        return slideService.update(slide);
    }

}
