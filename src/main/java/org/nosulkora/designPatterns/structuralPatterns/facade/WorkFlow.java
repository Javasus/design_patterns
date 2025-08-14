package org.nosulkora.designPatterns.structuralPatterns.facade;

public class WorkFlow {
    Deliverer deliverer = new Deliverer();
    Job job = new Job();
    Order order = new Order();

    public void deliveryOfGoods() {
        job.doDeliver();
        order.startDelivery();
        deliverer.delivered(order);
    }
}
