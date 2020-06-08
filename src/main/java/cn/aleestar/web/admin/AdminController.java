package cn.aleestar.web.admin;

import cn.aleestar.dto.Response;
import cn.aleestar.entity.Admin;
import cn.aleestar.entity.User;
import cn.aleestar.enums.ResponseEnum;
import cn.aleestar.service.impl.AdminService;
import cn.aleestar.service.impl.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import javax.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private UserService userService;

    @PutMapping
    public Response update(@RequestBody Admin admin){
        return adminService.update(admin);
    }

    @GetMapping
    public Response info(){
        Admin admin = adminService.findOne();
        admin.setPassword(null);
        admin.setSalt(null);
        return Response.info(ResponseEnum.OK, admin);
    }

    @GetMapping("/isLogin")
    public Response timer(){
        //当前方法为接收前台定时请求，无实际操作
        System.err.println("定时请求");
        return Response.info(ResponseEnum.OK);
    }

    /**
     * 主动推送链接到百度
     * @param url
     * @return
     */
    @PostMapping("/baidu")
    public Response baiduInclude(@RequestParam("url") String url){
        String apiUrl = "http://data.zz.baidu.com/urls?site=https://www.aleestar.cn&token=oT58KgQL6TlvmQC0";
        HttpHeaders headers = new HttpHeaders();
        headers.add("Host", "data.zz.baidu.com");
        headers.add("User-Agent", "curl/7.12.1");
        headers.add("Content-Length", "83");
        headers.add("Content-Type", "text/plain");
        HttpEntity<String> entity = new HttpEntity<>(url, headers);
        String result = restTemplate.postForObject(apiUrl, entity, String.class);
        return Response.info(ResponseEnum.OK, result);
    }

    @PostMapping("/visit")
    public Response visitUser(HttpServletRequest request){
        String ip = request.getHeader("ipAddress");
        Date now = new Date();
        User user = userService.findByIp(ip);
        if(user != null){
            userService.update(user);
        }else{
            user = new User();
            user.setIp(ip).setLastVisitTime(now).setVisitTime(now).setState(1);
            userService.save(user);
        }
        return Response.info(ResponseEnum.OK);
    }

}
