package org.nosulkora.designPatterns.structuralPatterns.bridge;

public class OrderCreator {
    public static void main(String[] args) {
        Order [] orders = {
                new OzonOrder(new PizzaDeliverer()),
                new PizzaOrder(new OzonDeliverer())
        };

        for (Order order: orders) {
            order.deliverOrder();
        }
    }
}
