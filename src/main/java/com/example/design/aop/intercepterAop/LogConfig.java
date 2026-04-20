package com.example.design.aop.intercepterAop;

import org.springframework.aop.support.DefaultPointcutAdvisor;
import org.springframework.aop.support.annotation.AnnotationMatchingPointcut;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@Configuration
@EnableAspectJAutoProxy  // 启用 AOP
public class LogConfig {
    
    @Bean
    public LogInterceptor logInterceptor() {
        return new LogInterceptor();
    }
    
    @Bean
    public DefaultPointcutAdvisor logAdvisor(LogInterceptor logInterceptor) {
        // 定义切点：匹配 @Log 注解
        AnnotationMatchingPointcut pointcut =
            new AnnotationMatchingPointcut(null, Log.class);
        
        // 组装切面
        return new DefaultPointcutAdvisor(pointcut, logInterceptor);
    }
}
