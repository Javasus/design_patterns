package org.nosulkora.designPatterns.generatingPatterns.factory;

public class CarDeliveryManFactory implements DeliveryManFactory{
    @Override
    public Deliveryman createDeliveryMan() {
        return new CarDeliveryMan();
    }
}
