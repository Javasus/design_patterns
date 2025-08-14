package org.nosulkora.designPatterns.generatingPatterns.factory;

public class CarDeliveryMan implements Deliveryman{
    @Override
    public void Delivery() {
        System.out.println("Доставляю посылки на автомобиле!!");
    }
}
