package cn.aleestar.web.admin;

import cn.aleestar.dto.CacheConst;
import cn.aleestar.dto.Response;
import cn.aleestar.entity.Notice;
import cn.aleestar.entity.Slide;
import cn.aleestar.service.impl.NoticeService;
import cn.aleestar.web.BaseController;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import io.swagger.annotations.ApiOperation;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/admin/notice")
public class NoticeController extends BaseController {

    @Autowired
    private NoticeService noticeService;

    @ApiOperation("新增通知公告")
    @CacheEvict(value = CacheConst.NOTICE, allEntries = true, beforeInvocation = true)
    @RequiresPermissions("notice:insert")
    @PostMapping("/i")
    public Response insert(@RequestBody Notice notice){
        noticeService.save(notice);
        return Response.ok();
    }

    @ApiOperation("删除通知公告")
    @CacheEvict(value = CacheConst.NOTICE, allEntries = true, beforeInvocation = true)
    @RequiresPermissions("notice:delete")
    @DeleteMapping("/d/{id}")
    public Response delete(@PathVariable String id){
        noticeService.removeById(id);
        return Response.ok();
    }

    @ApiOperation("更新通知公告")
    @CacheEvict(value = CacheConst.NOTICE, allEntries = true, beforeInvocation = true)
    @RequiresPermissions("notice:update")
    @PutMapping("/u")
    public Response update(@RequestBody Notice notice){
        noticeService.updateById(notice);
        return Response.ok();
    }

}
