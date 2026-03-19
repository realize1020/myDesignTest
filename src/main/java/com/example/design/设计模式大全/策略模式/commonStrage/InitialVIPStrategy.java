package com.example.design.设计模式大全.策略模式.commonStrage;

/**
 * 初级VIP
 */
public class InitialVIPStrategy implements PriceStrategy {
    @Override
    public double calculatePrice(double fee) {
        return fee * 0.9;
    }
}