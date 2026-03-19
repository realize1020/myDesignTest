package com.example.design.设计模式大全.策略模式.commonStrage;

/**
 * 普通用户
 */
public class UserStrategy implements PriceStrategy {
    @Override
    public double calculatePrice(double fee) {
        return fee;
    }
}