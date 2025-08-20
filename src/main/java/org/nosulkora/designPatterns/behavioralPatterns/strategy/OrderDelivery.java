package org.nosulkora.designPatterns.behavioralPatterns.strategy;

public class OrderDelivery implements Activity {
    @Override
    public void justDoIt() {
        System.out.println("Курьер доставляет заказ!");
    }
}
