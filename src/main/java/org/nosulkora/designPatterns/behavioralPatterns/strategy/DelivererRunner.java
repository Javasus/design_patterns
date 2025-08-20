package org.nosulkora.designPatterns.behavioralPatterns.strategy;

public class DelivererRunner {
    public static void main(String[] args) {
        Deliverer deliverer = new Deliverer();

        deliverer.setActivity(new OrderSearch());
        deliverer.executeActivity();

        deliverer.setActivity(new OrderAssembly());
        deliverer.executeActivity();

        deliverer.setActivity(new OrderDelivery());
        deliverer.executeActivity();

        deliverer.setActivity(new ReceivePaymentForOrder());
        deliverer.executeActivity();

        deliverer.setActivity(new OrderSearch());
        deliverer.executeActivity();

    }
}
