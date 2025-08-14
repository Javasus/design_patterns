package org.nosulkora.designPatterns.structuralPatterns.decorator;

public class Order {
    public static void main(String[] args) {
        Deliverer deliverer = new EmptyDeliverer(new ManagerDeliverer(new OzonDeliverer()));

        System.out.println(deliverer.deliverOrder());
    }
}
