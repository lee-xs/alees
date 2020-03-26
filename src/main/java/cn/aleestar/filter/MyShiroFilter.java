package cn.aleestar.filter;

import cn.aleestar.dto.Response;
import cn.aleestar.enums.ResponseEnum;
import org.apache.shiro.web.filter.authc.UserFilter;

import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import java.io.IOException;

public class MyShiroFilter extends UserFilter {

    @Override
    protected void redirectToLogin(ServletRequest request, ServletResponse response) throws IOException {
        response.setContentType("application/json; charset=utf-8");
        response.getWriter().print(Response.info(ResponseEnum.ERR, "未登录"));
    }

}
