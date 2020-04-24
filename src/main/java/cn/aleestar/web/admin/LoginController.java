package cn.aleestar.web.admin;

import cn.aleestar.dto.Response;
import cn.aleestar.dto.SystemGlobalConst;
import cn.aleestar.entity.Admin;
import cn.aleestar.enums.ResponseEnum;
import cn.aleestar.service.impl.AdminService;
import cn.aleestar.utils.CheckUtils;
import cn.aleestar.utils.JwtUtils;
import cn.aleestar.utils.PasswordUtils;
import cn.hutool.crypto.digest.DigestUtil;
import com.alibaba.fastjson.JSONObject;
import lombok.extern.slf4j.Slf4j;
import org.apache.shiro.SecurityUtils;
import org.apache.shiro.authc.IncorrectCredentialsException;
import org.apache.shiro.authc.UnknownAccountException;
import org.apache.shiro.authc.UsernamePasswordToken;
import org.apache.shiro.subject.Subject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletResponse;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestController
public class LoginController {

    @Autowired
    private AdminService adminService;

    @PostMapping("/login1")
    public Response login1(
            @RequestParam(value = "username", required = false) String username,
            @RequestParam(value = "password", required = false) String password,
            HttpServletResponse response){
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
            map.put("token", DigestUtil.sha256Hex(SystemGlobalConst.SINGNATURE_TOKEN + subject.getPrincipal()));
            //response.addCookie(new Cookie("token", DigestUtil.sha256Hex(SystemGlobalConst.SINGNATURE_TOKEN + subject.getPrincipal())));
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

    @PostMapping("/login")
    public Response login(
            @RequestParam(value = "username", required = false) String username,
            @RequestParam(value = "password", required = false) String password){
        if(CheckUtils.isNullStr(username,password)){
            return Response.info(ResponseEnum.PARAMETER_IS_NULL);
        }

        Admin admin = adminService.findAdminByUsername(username);
        if(admin == null){
            return Response.info(ResponseEnum.USER_NOT_EXIST);
        }
        if(!admin.getPassword().equals(PasswordUtils.encryption(admin.getSalt(), password))){
            return Response.info(ResponseEnum.PASSWORD_ERROR);
        }
        Map map = new HashMap();
        map.put("token", JwtUtils.sign(username));
        return Response.info(ResponseEnum.LOGIN, map);
//
//        System.err.println("login start");
//        Subject subject = SecurityUtils.getSubject();
//        UsernamePasswordToken usernamePasswordToken = new UsernamePasswordToken(username,password);
//        System.err.println("login 22222");
//        try {
//            subject.login(usernamePasswordToken);
//            System.err.println("login 3333");
//            if(subject.isAuthenticated()){
//                String token = JwtUtils.sign(username);
//
//                return Response.info(ResponseEnum.LOGIN, map);
//            }
//        } catch (UnknownAccountException e){
//            //用户名不存在
//            return Response.info(ResponseEnum.USER_NOT_EXIST);
//        } catch (IncorrectCredentialsException e){
//            //密码错误
//            return Response.info(ResponseEnum.PASSWORD_ERROR);
//        } catch (Exception e){
//            //系统错误
//            return Response.info(ResponseEnum.SYSTEM_UNKNOWN_ERROR);
//        }
//        return Response.info(ResponseEnum.ERR);
    }
}
