package cn.aleestar.filter;

import cn.aleestar.dto.JwtToken;
import cn.aleestar.dto.ResponseStatus;
import com.alibaba.fastjson.JSONObject;
import lombok.extern.slf4j.Slf4j;
import org.apache.shiro.SecurityUtils;
import org.apache.shiro.web.filter.authc.BasicHttpAuthenticationFilter;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.RequestMethod;

import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@Slf4j
public class JwtFilter extends BasicHttpAuthenticationFilter {


    /**
     * 如果带有 token，则对 token 进行检查，否则直接通过
     */
    @Override
    protected boolean onAccessDenied(ServletRequest request, ServletResponse response, Object mappedValue) {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;
        String token = req.getHeader("token");
        if(token == null || token == "" || token == "undefined"){
            sendResponse(res, ResponseStatus.LOGIN_DISABLED, "登录失效或未登录");
            return false;
        }else{
            JwtToken jwtToken = new JwtToken(token);
            try{
                getSubject(request, response).login(jwtToken);
            }catch (Exception e){
                sendResponse(res, ResponseStatus.LOGIN_DISABLED, e.getMessage());
                return false;
            }
            return true;
        }
    }

    /**
     * 执行登陆操作
     */
//    @Override
//    protected boolean executeLogin(ServletRequest request, ServletResponse response) {
//        HttpServletRequest req = (HttpServletRequest) request;
//        String token = req.getHeader("token");
//        JwtToken jwtToken = new JwtToken(token);
//        // 提交给realm进行登入，如果错误它会抛出异常并被捕获
//
//        try{
//            getSubject(request, response).login(jwtToken);
//        }catch (Exception e){
//            return false;
//        }
//        // 如果没有抛出异常则代表登入成功，返回true
//        return true;
//    }

    /**
     * 对跨域提供支持
     */
    @Override
    protected boolean preHandle(ServletRequest request, ServletResponse response) throws Exception {
        HttpServletRequest httpServletRequest = (HttpServletRequest) request;
        HttpServletResponse httpServletResponse = (HttpServletResponse) response;
        httpServletResponse.setHeader("Access-control-Allow-Origin", httpServletRequest.getHeader("Origin"));
        httpServletResponse.setHeader("Access-Control-Allow-Methods", "GET,POST,OPTIONS,PUT,DELETE");
        httpServletResponse.setHeader("Access-Control-Allow-Headers", httpServletRequest.getHeader("Access-Control-Request-Headers"));
        // 跨域时会首先发送一个option请求，这里我们给option请求直接返回正常状态
        if (httpServletRequest.getMethod().equals(RequestMethod.OPTIONS.name())) {
            httpServletResponse.setStatus(HttpStatus.OK.value());
            return false;
        }
        return super.preHandle(request, response);
    }

    /**
     * 反正信息
     * @param response
     * @param code
     * @param message
     */
    private void sendResponse(HttpServletResponse response, int code, String message){
        response.setContentType("application/json; charset=utf-8");
        JSONObject o = new JSONObject();
        o.put("code", code);
        o.put("message", message);
        try {
            response.setStatus(HttpStatus.OK.value());
            response.getWriter().write(o.toJSONString());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
