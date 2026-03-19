package com.example.design.设计模式大全.策略模式.commonStrage;


/**
 * 中级VIP
 */
public class IntermediateVIPStrategy implements PriceStrategy {
    @Override
    public double calculatePrice(double fee) {
        return fee * 0.8;
    }
}
