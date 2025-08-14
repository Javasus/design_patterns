package org.nosulkora.designPatterns.structuralPatterns.decorator;

public class DelivererDecorator implements Deliverer{
    Deliverer deliverer;

    public DelivererDecorator(Deliverer deliverer) {
        this.deliverer = deliverer;
    }

    @Override
    public String deliverOrder() {
        return deliverer.deliverOrder();
    }
}
