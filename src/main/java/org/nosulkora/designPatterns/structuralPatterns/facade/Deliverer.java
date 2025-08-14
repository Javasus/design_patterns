package org.nosulkora.designPatterns.structuralPatterns.facade;

public class Deliverer {
    public void delivered(Order order) {
        if (order.isActiveDelivery()) {
            System.out.println("deliverer delivers goods!");
        } else {
            System.out.println("deliverer chats with colleagues...");
        }
    }
}
