package cn.aleestar.web.admin;

import cn.aleestar.dto.Response;
import cn.aleestar.entity.Notice;
import cn.aleestar.service.impl.NoticeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/notice")
public class NoticeController {

    @Autowired
    private NoticeService noticeService;

    @PostMapping
    public Response save(@RequestBody Notice notice){
        return noticeService.save(notice);
    }

    @DeleteMapping("/{id}")
    public Response delete(@PathVariable Integer id){
        return noticeService.delete(id);
    }


    @PutMapping
    public Response update(@RequestBody Notice notice){
        return noticeService.update(notice);
    }

    @PutMapping("/state/{id}/{state}")
    public Response updateState(@PathVariable("id") Integer id, @PathVariable("state") Integer state){
        return noticeService.updateState(id, state);
    }
}
