package cn.aleestar.aop;

import cn.aleestar.entity.User;
import cn.aleestar.service.impl.UserService;
import cn.aleestar.utils.IpUtils;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.servlet.http.HttpServletRequest;
import java.util.Date;

/**
 * AOP 拦截访问 对访客,访问日志记录进行记录
 *
 * 2019/3/25
 */
@Slf4j
@Component
@Aspect
public class VisitAop {

    @Autowired
    private HttpServletRequest request;

    @Autowired
    private UserService userService;

    @Pointcut("execution(public * cn.aleestar.web.front.*.*(..))")
    public void executionService(){}

    @Around("executionService()")
    public Object around(ProceedingJoinPoint pjp){

        System.err.println(request.getRemoteAddr());
        System.err.println(request.getRemoteAddr());
        System.err.println(request.getRemoteHost());
        System.err.println(request.getRemoteUser());


        String ip = IpUtils.getIpAddress(request);
        //String ip = request.getHeader("ipAddress");
        if(ip != null){
            Date now = new Date();
            User user = userService.findByIp(ip);
            if(user != null){
                userService.update(user);
            }else{
                user = new User();
                user.setIp(ip)
                        .setLastVisitTime(now)
                        .setVisitTime(now)
                        .setState(1);
                userService.save(user);
            }

        }

        Object result = null;
        try{
            result = pjp.proceed();
        }catch (Throwable e){
            e.printStackTrace();
        }
        //返回原本应该执行的方法的返回值
        return result;
    }


//  SecurityUtils.getSubject()
//    @After("executionService()")
//    public Object after(){
//
//        Subject subject =  SecurityUtils.getSubject();
//        Session session = subject.getSession();
//
//
//    }


}
