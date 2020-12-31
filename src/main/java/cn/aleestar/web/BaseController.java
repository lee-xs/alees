package cn.aleestar.web;

import cn.aleestar.dto.Response;
import cn.aleestar.enums.ResponseEnum;
import org.apache.shiro.authz.UnauthorizedException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BaseController {

    @ExceptionHandler({UnauthorizedException.class})
    public Response authorizationException(){
        return Response.info(ResponseEnum.ERR, "无操作权限！");
    }

}
