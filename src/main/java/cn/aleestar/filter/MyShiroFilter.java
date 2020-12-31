package cn.aleestar.filter;

import org.apache.shiro.web.filter.authc.UserFilter;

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