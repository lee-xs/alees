package cn.aleestar.web.admin;

import cn.aleestar.dto.Response;
import cn.aleestar.enums.ResponseEnum;
import cn.aleestar.utils.CheckUtils;
import com.alibaba.fastjson.JSONObject;
import lombok.extern.slf4j.Slf4j;
import org.apache.shiro.SecurityUtils;
import org.apache.shiro.authc.IncorrectCredentialsException;
import org.apache.shiro.authc.UnknownAccountException;
import org.apache.shiro.authc.UsernamePasswordToken;
import org.apache.shiro.subject.Subject;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestController
public class LoginController {

    @PostMapping("/login")
    public Response login(
            @RequestParam(value = "username", required = false) String username,
            @RequestParam(value = "password", required = false) String password){
        log.debug("LoginController-----[开始进行登录验证]");

        if(CheckUtils.isNullStr(username,password)){
            return Response.info(ResponseEnum.PARAMETER_IS_NULL);
        }

        Subject subject = SecurityUtils.getSubject();
        UsernamePasswordToken token = new UsernamePasswordToken(username,password);
        try {
            subject.login(token);
            //是否成功登陆
            System.out.println("是否登陆成功:" + subject.isAuthenticated());
            Map map = new HashMap();
            map.put("token", subject.getPrincipal().hashCode());
            return Response.info(ResponseEnum.LOGIN, map);
        } catch (UnknownAccountException e){
            //用户名不存在
            return Response.info(ResponseEnum.USER_NOT_EXIST);
        } catch (IncorrectCredentialsException e){
            //密码错误
            return Response.info(ResponseEnum.PASSWORD_ERROR);
        } catch (Exception e){
            //系统错误
            return Response.info(ResponseEnum.SYSTEM_UNKNOWN_ERROR);
        }
    }
}
