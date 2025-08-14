package org.nosulkora.designPatterns.structuralPatterns.bridge;

public abstract class Order {
    protected Deliverer deliverer;

    protected Order (Deliverer deliverer) {
        this.deliverer = deliverer;
    }

    public abstract void deliverOrder();
}
