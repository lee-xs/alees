package cn.aleestar.web.front;

import cn.aleestar.dto.Response;
import cn.aleestar.entity.User;
import cn.aleestar.enums.ResponseEnum;
import cn.aleestar.intefaces.LogsRecord;
import cn.aleestar.service.impl.LogService;
import cn.aleestar.service.impl.UserService;
import cn.aleestar.utils.SnowFlakeUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Date;


@RestController
@RequestMapping("/user")
public class FrontUserController {

    @Autowired
    private UserService userService;
    @Autowired
    private LogService logService;

    //用户分页
    @ApiOperation("用户分页")
    @GetMapping("/s/page")
    public Response page(@RequestParam(value = "pageCode", required = false, defaultValue = "1") Integer pageCode,
                         @RequestParam(value = "pageSize", required = true) Integer pageSize){
        Page<User> page = new Page<>(pageCode, pageSize);
        return Response.ok(userService.page(page));
    }

    //用户访问记录
    @ApiOperation("用户访问记录")
    @PostMapping("/i/visit/{ip}")
    public Response visitUser(@PathVariable String ip){
        Date now = new Date();
        User user = userService.findByIp(ip);
        if(user != null){
            userService.updateById(user);
        }else{
            user = new User();
            user.setId(String.valueOf(SnowFlakeUtils.nextId()))
                .setIp(ip)
                .setLastVisitTime(now)
                .setVisitTime(now)
                .setStatus("1");
            userService.save(user);
        }
        //记录访问日志
        logService.insert(LogsRecord.VISIT, "", ip);
        return Response.info(ResponseEnum.OK);
    }

    @PutMapping("/subscribe/{ipAddress}/email/{email}")
    public Response subscribe(@PathVariable("ipAddress") String ipAddress, @PathVariable("email") String email){
        return userService.updateSubscribe(ipAddress, email);
    }

}
