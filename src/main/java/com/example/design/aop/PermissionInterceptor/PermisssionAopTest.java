package com.example.design.aop.PermissionInterceptor;

import com.example.design.aop.intercepterAop.UserService;
import org.bytedeco.librealsense.context;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.context.ConfigurableApplicationContext;


@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
public class PermisssionAopTest {
    public static void main(String[] args) {
        SpringApplication.run(PermisssionAopTest.class, args);
    }

}
