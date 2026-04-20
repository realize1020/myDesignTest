package com.example.design.aop.PermissionInterceptor;

import org.aopalliance.intercept.MethodInterceptor;
import org.aopalliance.intercept.MethodInvocation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;
import java.nio.file.AccessDeniedException;


// 2. 编写拦截器
@Component
public class PermissionInterceptor implements MethodInterceptor {
    
    @Autowired
    private PermissionService permissionService;
    
    @Override
    public Object invoke(MethodInvocation invocation) throws Throwable {
        Method method = invocation.getMethod();
        RequirePermission annotation = method.getAnnotation(RequirePermission.class);
        
        if (annotation != null) {
            String permission = annotation.value();
            
            // 动态校验权限
            if (!permissionService.hasPermission(permission)) {
                throw new AccessDeniedException("无权限访问: " + permission);
            }
        }
        
        return invocation.proceed();
    }
}




