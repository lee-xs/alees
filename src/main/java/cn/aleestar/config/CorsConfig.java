package cn.aleestar.config;

import org.springframework.context.annotation.Configuration;

/**
 * 解决跨域问题
 * 2019/2/26
 */

@Configuration
public class CorsConfig {

//    @Bean
//    public CorsConfiguration buildConfig(){
//        CorsConfiguration corsConfiguration = new CorsConfiguration();
//        //允许任何域名使用
//        corsConfiguration.addAllowedOrigin("*");//1
//        //允许任何头
//        corsConfiguration.addAllowedHeader("*");//2
//        //允许任何方法(post.get等)
//        corsConfiguration.addAllowedMethod("*");//3
//        return corsConfiguration;
//    }
//
//    @Bean
//    public CorsFilter coreFilter(){
//        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
//        source.registerCorsConfiguration("/**",buildConfig());//4
//        return new CorsFilter(source);
//    }
}
