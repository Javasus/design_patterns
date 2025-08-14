package org.nosulkora.designPatterns.generatingPatterns.factory;

public class FootDeliveryGuy implements Deliveryman{
    @Override
    public void Delivery() {
        System.out.println("Доставляю посылки пешком!!");
    }
}
