package cn.aleestar.config;

import cn.aleestar.filter.MyShiroFilter;
import cn.aleestar.realm.AdminRealm;
import lombok.extern.slf4j.Slf4j;
import org.apache.shiro.authc.credential.HashedCredentialsMatcher;
import org.apache.shiro.codec.Base64;
import org.apache.shiro.realm.Realm;
import org.apache.shiro.spring.web.ShiroFilterFactoryBean;
import org.apache.shiro.web.mgt.CookieRememberMeManager;
import org.apache.shiro.web.mgt.DefaultWebSecurityManager;
import org.apache.shiro.web.servlet.SimpleCookie;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.servlet.Filter;
import java.util.LinkedHashMap;
import java.util.Map;

@Slf4j
@Configuration
public class ShiroConfig {

    /**
     * 创建ShiroFilterFactoryBean
     * @param securityManager
     * @return
     */
    @Bean
    public ShiroFilterFactoryBean shiroFilterFactoryBean(@Qualifier("securityManager") DefaultWebSecurityManager securityManager){
        log.debug("加载ShiroConfig-----[shiroFilterFactoryBean]");
        ShiroFilterFactoryBean shiroFilterFactoryBean = new ShiroFilterFactoryBean();
        //设置安全管理器 SecurityManager
        shiroFilterFactoryBean.setSecurityManager(securityManager);

        //设置自定义filter返回数据
        Map<String, Filter> filters = shiroFilterFactoryBean.getFilters();
        filters.put("authc", new MyShiroFilter());
        shiroFilterFactoryBean.setFilters(filters);

        //设置登陆页面
        //shiroFilterFactoryBean.setLoginUrl("/login");
        //未认证的跳转页面
        //shiroFilterFactoryBean.setUnauthorizedUrl("/login");

        /**
         * 常见过滤器:
         * anon:无需认证(登录)可以访问
         * authc:必须认证才可以访问
         * user:如果使用Remember Me的功能,可以直接访问
         * perams:该资源必须得到资源权限才可以访问
         * role:该资源必须得到角色权限才可以访问
         * logout:退出登陆
         */
        Map<String,String> filterChainDefinitionMap = new LinkedHashMap<>();
        //静态资源
        //filterChainDefinitionMap.put("/upload","anon");

        //直接访问
        //filterChainDefinitionMap.put("/admin/login","anon");
        //filterChainDefinitionMap.put("/admin/image/**","anon");
        //认证访问
        filterChainDefinitionMap.put("/admin/**","authc");

        shiroFilterFactoryBean.setFilterChainDefinitionMap(filterChainDefinitionMap);
        return shiroFilterFactoryBean;
    }

    /**
     * 创建SecurityManager对象
     * @return
     */
    @Bean(name = "securityManager")
    public DefaultWebSecurityManager securityManager(){
        log.debug("加载ShiroConfig-----[securityManager]");
        DefaultWebSecurityManager securityManager = new DefaultWebSecurityManager();
        //关联Realm
        securityManager.setRealm(adminRealm(hashedCredentialsMatcher()));
        //注入记住我管理器
        securityManager.setRememberMeManager(rememberMeManager());
        return securityManager;
    }

    /**
     * 设置realm处理方式
     * @param hashedCredentialsMatcher
     * @return
     */
    @Bean(name = "adminRealm")
    public Realm adminRealm(HashedCredentialsMatcher hashedCredentialsMatcher){
        log.debug("加载ShiroConfig-----[adminRealm]");
        AdminRealm adminRealm = new AdminRealm();
        adminRealm.setCredentialsMatcher(hashedCredentialsMatcher);
        return adminRealm;
    }

    /**
     * 密码加密
     * @return
     */
    @Bean
    public HashedCredentialsMatcher hashedCredentialsMatcher(){
        log.debug("加载ShiroConfig-----[hashedCredentialsMatcher]");
        HashedCredentialsMatcher matcher = new HashedCredentialsMatcher();
        matcher.setHashAlgorithmName("MD5");
        matcher.setHashIterations(10);
        return matcher;
    }

    /**
     * 设置cookie的规则
     * @return
     */
    @Bean
    public SimpleCookie rememberMeCookie(){
        log.debug("加载ShiroConfig-----[rememberMeCookie]");
        SimpleCookie simpleCookie = new SimpleCookie("rememberMe");
        //记住我cookie生效时间30天 ,单位秒;
        simpleCookie.setMaxAge(2592000);
        //设置只允许http提交cookie
        simpleCookie.setHttpOnly(true);
        return simpleCookie;
    }

    /**
     * cookie管理对象;
     * @return
     */
    @Bean
    public CookieRememberMeManager rememberMeManager(){
        log.debug("加载ShiroConfig-----[rememberMeManager]");
        CookieRememberMeManager cookieRememberMeManager = new CookieRememberMeManager();
        cookieRememberMeManager.setCookie(rememberMeCookie());
        //rememberMe Cookie加密的密匙 建议每个项目都不一样 默认AEC算法 密匙长度(128 256 512)位
        cookieRememberMeManager.setCipherKey(Base64.decode("4AvVhmFLUs0KTA3Kprsdag=="));
        return cookieRememberMeManager;
    }

    /*@Bean
    public EhCacheManager ehCacheManager(){
        EhCacheManager ehCacheManager = new EhCacheManager();
        ehCacheManager.setCacheManagerConfigFile("classpath:config/ehcache-shiro.xml");
        return ehCacheManager;
    }*/

}
