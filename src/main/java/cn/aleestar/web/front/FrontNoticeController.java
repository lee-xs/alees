package cn.aleestar.web.front;

import cn.aleestar.dto.CacheConst;
import cn.aleestar.dto.Response;
import cn.aleestar.entity.Notice;
import cn.aleestar.enums.ResponseEnum;
import cn.aleestar.service.impl.NoticeService;
import cn.aleestar.utils.CheckUtils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/notice")
@RestController
public class FrontNoticeController {

    @Autowired
    private NoticeService noticeService;

    @ApiOperation("通知公告列表")
    @Cacheable(value = CacheConst.NOTICE)
    @GetMapping("/s/list")
    public Response list(){
        LambdaQueryWrapper<Notice> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(Notice::getStatus, "1");
        return Response.ok(noticeService.list(lambdaQueryWrapper));
    }

    @ApiOperation("通知公告分页列表")
    @GetMapping("/s/page")
    public Response page(
            @RequestParam(value = "pageCode", required = false, defaultValue = "1") Integer pageCode,
            @RequestParam(value = "pageSize", required = true) Integer pageSize){
        Page<Notice> page = new Page(pageCode, pageSize);
        return Response.ok(noticeService.page(page));
    }

}
