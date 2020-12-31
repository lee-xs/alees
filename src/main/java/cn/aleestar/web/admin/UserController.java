package cn.aleestar.web.admin;

import cn.aleestar.dto.CacheConst;
import cn.aleestar.dto.Response;
import cn.aleestar.entity.User;
import cn.aleestar.enums.ResponseEnum;
import cn.aleestar.service.impl.UserService;
import cn.aleestar.utils.PasswordUtils;
import cn.aleestar.web.BaseController;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiOperation;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/user")
public class UserController extends BaseController {

    @Autowired
    private UserService userService;

    //新增用户
    @ApiOperation("新增用户")
    @RequiresPermissions("user:insert")
    @PostMapping("/i")
    public Response insert(@RequestBody User user){
        userService.save(user);
        return Response.ok();
    }

    //删除用户
    @ApiOperation("删除用户")
    @RequiresPermissions("user:delete")
    @DeleteMapping("/d/{id}")
    public Response delete(@PathVariable String id){
        userService.removeById(id);
        return Response.ok();
    }

    //批量删除用户
    @ApiOperation("批量删除用户")
    @RequiresPermissions("user:delete")
    @DeleteMapping("/d/batch")
    public Response deleteBatch(@RequestBody List<String> ids){
        userService.removeByIds(ids);
        return Response.ok();
    }

    //更新个人资料信息
    @ApiOperation("更新个人资料信息")
    @CacheEvict(value = CacheConst.SITE, allEntries = true, beforeInvocation = true)
    @PutMapping("/u/info")
    public Response update(@RequestBody User user){
        //判断是否修改密码
        String password = user.getPassword();
        if(StringUtils.isNotEmpty(password)){
            String salt = userService.getById(user.getId()).getSalt();
            user.setPassword(PasswordUtils.encryption(salt, password));
        }
        userService.updateById(user);
        return Response.ok();
    }

    //更新用户信息
    @ApiOperation("更新用户信息")
    @RequiresPermissions("user:update")
    @PutMapping("/u/userinfo")
    public Response updateUserInfo(@RequestBody User user){
        userService.updateById(user);
        return Response.ok();
    }

}
