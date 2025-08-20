package org.nosulkora.designPatterns.behavioralPatterns.strategy;

public class OrderSearch implements Activity {
    @Override
    public void justDoIt() {
        System.out.println("Курьер ищет новый заказ для доставки!");
    }
}
