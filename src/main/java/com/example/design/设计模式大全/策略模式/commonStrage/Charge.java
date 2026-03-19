package com.example.design.设计模式大全.策略模式.commonStrage;


/**
 * 费用类
 */
public class Charge {
    private PriceStrategy strategy;

    public Charge(PriceStrategy strategy) {
        this.strategy = strategy;
    }

    public double price(double fee) {
        return strategy.calculatePrice(fee);
    }



}
