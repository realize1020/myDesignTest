package com.example.design.aop.intercepterAop;

import org.aopalliance.intercept.MethodInterceptor;
import org.aopalliance.intercept.MethodInvocation;
import org.springframework.stereotype.Component;

/**
 * spring内置的类型的aop方式
 * 1、@Aspect（声明式）业务级切面、快速开发、逻辑简单，代码量少、直观易懂
 *
 * 2、Interceptor（编程式）框架级封装、复杂逻辑、需要动态配置 灵活性高、可复用性强
 */
@Component
public class LogInterceptor implements MethodInterceptor {
    
    @Override
    public Object invoke(MethodInvocation invocation) throws Throwable {
        // 前置增强
        System.out.println("【日志】方法开始: " + invocation.getMethod().getName());
        
        try {
            Object result = invocation.proceed(); // 执行原方法
            return result;
        } catch (Exception e) {
            // 异常处理
            System.err.println("【日志】方法异常: " + e.getMessage());
            throw e;
        } finally {
            // 后置增强
            System.out.println("【日志】方法结束");
        }
    }
}
