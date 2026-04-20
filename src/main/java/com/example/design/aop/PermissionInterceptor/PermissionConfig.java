package com.example.design.aop.PermissionInterceptor;

import org.springframework.aop.support.DefaultPointcutAdvisor;
import org.springframework.aop.support.annotation.AnnotationMatchingPointcut;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;


// 3. 配置切面（关键：动态注册）
@Configuration
@EnableAspectJAutoProxy
public class PermissionConfig {
    
    @Bean
    public PermissionInterceptor permissionInterceptor() {
        return new PermissionInterceptor();
    }
    
    @Bean
    public DefaultPointcutAdvisor permissionAdvisor(PermissionInterceptor interceptor) {
        // 匹配所有带 @RequirePermission 的方法
        AnnotationMatchingPointcut pointcut =
            new AnnotationMatchingPointcut(null, RequirePermission.class);
        
        return new DefaultPointcutAdvisor(pointcut, interceptor);
    }
}