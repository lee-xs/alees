package cn.aleestar.filter;

import cn.aleestar.dto.ResponseStatus;
import cn.aleestar.dto.SystemGlobalConst;
import cn.aleestar.entity.Admin;
import cn.aleestar.entity.User;
import cn.hutool.crypto.digest.DigestUtil;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import org.apache.shiro.SecurityUtils;
import org.apache.shiro.web.filter.authc.FormAuthenticationFilter;
import org.apache.shiro.web.filter.authc.UserFilter;

import javax.security.auth.Subject;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;

public class MyShiroFilter extends UserFilter {

   /* @Override
    protected void redirectToLogin(ServletRequest request, ServletResponse response) throws IOException {
        response.setContentType("application/json; charset=utf-8");

        JSONObject o = new JSONObject();

        o.put("code", ResponseStatus.LOGIN_DISABLED);
        o.put("message", "登录失效或未登录");
        response.getWriter().write(o.toJSONString());
    }*/



}

class AuthFilter extends FormAuthenticationFilter {


    @Override
    protected boolean onAccessDenied(ServletRequest request, ServletResponse response) throws Exception {

        return false;
    }

    @Override
    protected boolean isAccessAllowed(ServletRequest request, ServletResponse response, Object mappedValue) {


        return false;
    }

}
