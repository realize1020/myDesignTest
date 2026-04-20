package com.example.design.aop.intercepterAop;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.context.ConfigurableApplicationContext;


@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
public class IntercepterAopTest {
    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(IntercepterAopTest.class, args);

        UserService service = context.getBean(UserService.class);

        service.createUser();

        context.close();
    }

}
