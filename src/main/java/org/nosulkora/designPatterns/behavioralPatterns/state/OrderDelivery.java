package org.nosulkora.designPatterns.behavioralPatterns.state;

public class OrderDelivery implements Activity{
    @Override
    public void justDoIt() {
        System.out.println("Курьер доставляет заказ!");
    }
}
