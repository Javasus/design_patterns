package org.nosulkora.designPatterns.structuralPatterns.facade;

public class Order {
    private boolean activeDelivery;

    public boolean isActiveDelivery() {
        return activeDelivery;
    }

    public void startDelivery() {
        System.out.println("Delivery is active...");
        activeDelivery = true;
    }

    public void finishDelivery() {
        System.out.println("Delivery is not active...");
        activeDelivery = false;
    }
}
