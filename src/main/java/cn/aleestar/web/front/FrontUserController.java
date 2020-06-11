package cn.aleestar.web.front;

import cn.aleestar.dto.Response;
import cn.aleestar.entity.User;
import cn.aleestar.enums.ResponseEnum;
import cn.aleestar.service.impl.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.Date;


@RestController
@RequestMapping("/user")
public class FrontUserController {

    @Autowired
    private UserService userService;

    @GetMapping("/page")
    public Response page(@RequestParam(value = "pageCode", required = false, defaultValue = "1") Integer pageCode,
                         @RequestParam(value = "pageSize", required = true) Integer pageSize){
        return Response.info(ResponseEnum.OK, userService.page(pageCode, pageSize));
    }

    @PostMapping("/visit")
    public Response visitUser(@RequestParam("ipAddress") String ipAddress){
        Date now = new Date();
        User user = userService.findByIp(ipAddress);
        if(user != null){
            userService.update(user);
        }else{
            user = new User();
            user.setIp(ipAddress).setLastVisitTime(now).setVisitTime(now).setState(1);
            userService.save(user);
        }
        return Response.info(ResponseEnum.OK);
    }

    @PutMapping("/subscribe/{ipAddress}/email/{email}")
    public Response subscribe(@PathVariable("ipAddress") String ipAddress, @PathVariable("email") String email){
        return userService.updateSubscribe(ipAddress, email);
    }
}
