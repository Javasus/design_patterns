package org.nosulkora.designPatterns.structuralPatterns.bridge;

public class PizzaOrder extends Order {
    protected PizzaOrder(Deliverer deliverer) {
        super(deliverer);
    }

    @Override
    public void deliverOrder() {
        System.out.println("Заказ с пиццей в процессе доставки!!!");
        deliverer.deliverOrder();
    }
}
