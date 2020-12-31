package cn.aleestar.realm;

import cn.aleestar.dto.JwtToken;
import cn.aleestar.entity.Permission;
import cn.aleestar.entity.Role;
import cn.aleestar.entity.User;
import cn.aleestar.enums.UserStatusEnum;
import cn.aleestar.service.impl.PermissionService;
import cn.aleestar.service.impl.RoleService;
import cn.aleestar.service.impl.UserService;
import cn.aleestar.utils.JwtUtils;
import com.alibaba.druid.util.StringUtils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import lombok.extern.slf4j.Slf4j;
import org.apache.shiro.authc.AuthenticationException;
import org.apache.shiro.authc.AuthenticationInfo;
import org.apache.shiro.authc.AuthenticationToken;
import org.apache.shiro.authc.SimpleAuthenticationInfo;
import org.apache.shiro.authz.AuthorizationInfo;
import org.apache.shiro.authz.SimpleAuthorizationInfo;
import org.apache.shiro.realm.AuthorizingRealm;
import org.apache.shiro.subject.PrincipalCollection;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.ObjectUtils;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Slf4j
public class JwtRealm extends AuthorizingRealm {

    @Autowired
    private UserService userService;
    @Autowired
    private RoleService roleService;
    @Autowired
    private PermissionService permissionService;

    /**
     * 必须重写此方法，不然Shiro会报错
     */
    @Override
    public boolean supports(AuthenticationToken token) {
        return token instanceof JwtToken;
    }

    @Override
    protected AuthorizationInfo doGetAuthorizationInfo(PrincipalCollection principalCollection) {
        log.warn("====================Shiro权限认证开始====================");
        String username = JwtUtils.getUsername(principalCollection.toString());
        User user = (User) principalCollection.getPrimaryPrincipal();
        SimpleAuthorizationInfo authorizationInfo = new SimpleAuthorizationInfo();
        /**
         * 此处把当前subject对应的所有角色信息交给shiro，调用hasRole的时候就根据这些role信息判断
         */
        Role role = roleService.getOne(new LambdaQueryWrapper<Role>().eq(Role::getId, user.getRoleId()));
        authorizationInfo.addRole(role.getName());
        /**
         * 此处把当前subject对应的权限信息交给shiro，当调用hasPermission的时候就会根据这些信息判断
         */
        List<Permission> permissionList = permissionService.findPermissionList(role.getId());
        Set<String> permissionNameSet = permissionList.stream().map(Permission::getCode).collect(Collectors.toSet());
        authorizationInfo.setStringPermissions(permissionNameSet);
        return authorizationInfo;
    }

    @Override
    protected AuthenticationInfo doGetAuthenticationInfo(AuthenticationToken authenticationToken) throws AuthenticationException {
        log.warn("====================Shiro身份认证开始====================");
        String token = (String) authenticationToken.getPrincipal();
        // 解密获得username，用于和数据库进行对比
        String username = JwtUtils.getUsername(token);
        if (StringUtils.isEmpty(username)) {
            throw new AuthenticationException("token非法无效!");
        }
        // 查询用户信息
        User user = userService.findByUsername(username);
        if(ObjectUtils.isEmpty(user)){
            throw new AuthenticationException("用户不存在!");
        }
        // 判断用户状态
        if (!UserStatusEnum.normal.status.equals(user.getStatus())) {
            throw new AuthenticationException("账号状态不正常,请联系管理员!");
        }
        //校验token
        if(!JwtUtils.verify(token, username)){
            throw new AuthenticationException("身份认证失败");
        }
        return new SimpleAuthenticationInfo(user, token, "JwtRealm");
    }

}
