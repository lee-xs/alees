package cn.aleestar.web.front;

import cn.aleestar.dto.Response;
import cn.aleestar.entity.Log;
import cn.aleestar.enums.ResponseEnum;
import cn.aleestar.service.impl.LogService;
import cn.aleestar.service.impl.UserService;
import cn.aleestar.utils.CheckUtils;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/log")
public class FrontLogController {

    @Autowired
    private LogService logService;
    @Autowired
    private UserService userService;

    @ApiOperation("日志分类列表")
    @GetMapping("/s/page")
    public Response page(
            @RequestParam(value = "pageCode", required = false, defaultValue = "1") Integer pageCode,
            @RequestParam(value = "pageSize", required = true) Integer pageSize){
        Page<Log> page = new Page<>(pageCode, pageSize);
        IPage<Log> pageList = logService.page(page);
        List<Log> logList = pageList.getRecords();
        logList.forEach(log -> log.setUser(userService.getById(log.getUserId())));
        pageList.setRecords(logList);
        return Response.info(ResponseEnum.OK, pageList);
    }

}
