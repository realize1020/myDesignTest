package com.example.design.设计模式大全.策略模式.springStrage;


import org.springframework.stereotype.Component;

@Component
@UserTypeAnnotation(userType = 4)
//高级会员
public class UserStrategy implements PriceStrategy {
    public double calculatePrice(double cost) {
        return cost;
    }
}

