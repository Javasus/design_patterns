package org.nosulkora.designPatterns.behavioralPatterns.state;

public class OrderAssembly implements Activity {
    @Override
    public void justDoIt() {
        System.out.println("Курьер собирает заказ для клиента!");
    }
}
