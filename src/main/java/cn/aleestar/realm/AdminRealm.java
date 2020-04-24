package cn.aleestar.realm;

import cn.aleestar.entity.Admin;
import cn.aleestar.service.impl.AdminService;
import lombok.extern.slf4j.Slf4j;
import org.apache.shiro.authc.*;
import org.apache.shiro.authz.AuthorizationInfo;
import org.apache.shiro.realm.AuthorizingRealm;
import org.apache.shiro.subject.PrincipalCollection;
import org.apache.shiro.util.ByteSource;
import org.springframework.beans.factory.annotation.Autowired;

@Slf4j
public class AdminRealm extends AuthorizingRealm {

    @Autowired
    private AdminService adminService;

    /**
     * 权限验证
     * @param principals
     * @return
     */
    @Override
    protected AuthorizationInfo doGetAuthorizationInfo(PrincipalCollection principals) {
        return null;
    }

    /**
     * 身份认证
     * @param token
     * @return
     * @throws AuthenticationException
     */
    @Override
    protected AuthenticationInfo doGetAuthenticationInfo(AuthenticationToken token) throws AuthenticationException {
        System.err.println("AuthorizingRealm[正在进行身份认证]");

        String username = (String)token.getPrincipal();
        System.err.println(adminService == null);
        if(username == "" || username == null){
            return null;
        }

        Admin admin = adminService.findAdminByUsername(username);

        if(admin == null){
            throw new UnknownAccountException();
        }

        String password = admin.getPassword();

        SimpleAuthenticationInfo simpleAuthenticationInfo = new SimpleAuthenticationInfo(
                username,
                password,
                "AdminRealm"
        );

        simpleAuthenticationInfo.setCredentialsSalt(ByteSource.Util.bytes(admin.getSalt()));
        return simpleAuthenticationInfo;
    }

}
