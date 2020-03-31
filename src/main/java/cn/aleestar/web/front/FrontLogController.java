package cn.aleestar.web.front;

import cn.aleestar.dto.Response;
import cn.aleestar.enums.ResponseEnum;
import cn.aleestar.service.impl.LogService;
import cn.aleestar.utils.CheckUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/log")
public class FrontLogController {

    @Autowired
    private LogService logService;

    @GetMapping("/page")
    public Response page(
            @RequestParam(value = "pageCode", required = false, defaultValue = "1") Integer pageCode,
            @RequestParam(value = "pageSize", required = true) Integer pageSize){
        if(CheckUtils.isNullInt(pageSize)){
            return Response.info(ResponseEnum.PARAMETER_ERROR);
        }
        return Response.info(ResponseEnum.OK, logService.findPage(pageCode, pageSize));
    }
}
