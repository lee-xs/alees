package cn.alees.web;

import cn.alees.dto.Response;
import org.apache.shiro.authz.UnauthorizedException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BaseController {

    @ExceptionHandler({UnauthorizedException.class})
    public Response authorizationException(){
        return Response.err("无操作权限！");
    }

}
