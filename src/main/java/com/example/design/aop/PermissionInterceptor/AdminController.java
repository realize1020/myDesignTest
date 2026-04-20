package com.example.design.aop.PermissionInterceptor;

import org.springframework.web.bind.annotation.*;

// 4. 使用
@RestController
@RequestMapping("/admin")
public class AdminController {
    
    @RequirePermission("admin")
    @GetMapping("/users")
    public void listUsers() {
        System.out.println("列出所有用户");
    }
    
    @RequirePermission("other")
    @DeleteMapping("/deleteUser")
    public void deleteUser() {
        System.out.println("删除用户");
    }
}