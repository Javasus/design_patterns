package org.nosulkora.designPatterns.structuralPatterns.bridge;

public class OzonOrder extends Order{
    protected OzonOrder(Deliverer deliverer) {
        super(deliverer);
    }

    @Override
    public void deliverOrder() {
        System.out.println("Заказ озона в процессе доставки в пункт выдачи!!!");
        deliverer.deliverOrder();
    }
}
