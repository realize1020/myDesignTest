package com.example.design.aop.intercepterAop;

import org.springframework.stereotype.Service;

@Service
public class UserService {
    
    @Log("创建用户")  // ← 只需加注解
    public void createUser() {
        // 业务逻辑
        System.out.println("createUser.............................");
    }
}
