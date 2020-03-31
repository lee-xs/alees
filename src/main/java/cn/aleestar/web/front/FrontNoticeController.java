package cn.aleestar.web.front;

import cn.aleestar.dto.Response;
import cn.aleestar.enums.ResponseEnum;
import cn.aleestar.service.impl.NoticeService;
import cn.aleestar.utils.CheckUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/notice")
@RestController
public class FrontNoticeController {

    @Autowired
    private NoticeService noticeService;

    @GetMapping
    public Response findNotice(){
        return Response.info(ResponseEnum.OK, noticeService.findByState());
    }

    @GetMapping("/page")
    public Response page(
            @RequestParam(value = "pageCode", required = false, defaultValue = "1") Integer pageCode,
            @RequestParam(value = "pageSize", required = true) Integer pageSize){
        if(CheckUtils.isNullInt(pageSize)){
            return Response.info(ResponseEnum.PARAMETER_ERROR);
        }
        return Response.info(ResponseEnum.OK, noticeService.findPage(pageCode, pageSize));
    }

}
