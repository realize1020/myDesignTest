package com.example.design.aop.PermissionInterceptor;

import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class PermissionService {

    public Boolean hasPermission(String permission) {
        // 模拟权限检查逻辑
        System.out.println("检查权限...");
        if(permission.equals("admin")) {
            return true; // 模拟管理员权限
        }else{
            Random random = new Random();
            return random.nextBoolean(); // 模拟随机权限结果
        }
    }
}
