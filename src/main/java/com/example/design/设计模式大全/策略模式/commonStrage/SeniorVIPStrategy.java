package com.example.design.设计模式大全.策略模式.commonStrage;


/**
 * 高级VIP
 */
public class SeniorVIPStrategy implements PriceStrategy {
    @Override
    public double calculatePrice(double fee) {
        return fee * 0.7;
    }



}
