package cn.aleestar.web.admin;

import cn.aleestar.dto.Response;
import cn.aleestar.entity.Admin;
import cn.aleestar.enums.ResponseEnum;
import cn.aleestar.service.impl.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;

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

}
