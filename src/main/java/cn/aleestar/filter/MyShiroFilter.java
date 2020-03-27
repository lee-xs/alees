package cn.aleestar.filter;

import cn.aleestar.dto.ResponseStatus;
import com.alibaba.fastjson.JSONObject;
import org.apache.shiro.web.filter.authc.UserFilter;

import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import java.io.IOException;

public class MyShiroFilter extends UserFilter {

    @Override
    protected void redirectToLogin(ServletRequest request, ServletResponse response) throws IOException {
        response.setContentType("application/json; charset=utf-8");

        JSONObject o = new JSONObject();

        o.put("code", ResponseStatus.LOGIN_DISABLED);
        o.put("message", "登录失效或未登录");
        response.getWriter().write(o.toJSONString());
    }

}
