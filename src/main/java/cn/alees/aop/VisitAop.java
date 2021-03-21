package cn.alees.aop;

/**
 * AOP 拦截访问 对访客,访问日志记录进行记录
 *
 * 2019/3/25
 */
//@Slf4j
//@Component
//@Aspect
public class VisitAop {

//    @Autowired
//    private HttpServletRequest request;
//
//    @Autowired
//    private UserService userService;
//
//    @Pointcut("execution(public * cn.aleestar.web.front.*.*(..))")
//    public void executionService(){}
//
//    @Around("executionService()")
//    public Object around(ProceedingJoinPoint pjp){
//
//        System.err.println(request.getRemoteAddr());
//        System.err.println(request.getRemoteAddr());
//        System.err.println(request.getRemoteHost());
//        System.err.println(request.getRemoteUser());
//
//
//        String ip = IpUtils.getIpAddress(request);
//        //String ip = request.getHeader("ipAddress");
//        if(ip != null){
//            Date now = new Date();
//            User user = userService.findByIp(ip);
//            if(user != null){
//                userService.update(user);
//            }else{
//                user = new User();
//                user.setIp(ip)
//                        .setLastVisitTime(now)
//                        .setVisitTime(now)
//                        .setState(1);
//                userService.save(user);
//            }
//
//        }
//
//        Object result = null;
//        try{
//            result = pjp.proceed();
//        }catch (Throwable e){
//            e.printStackTrace();
//        }
//        //返回原本应该执行的方法的返回值
//        return result;
//    }



}
