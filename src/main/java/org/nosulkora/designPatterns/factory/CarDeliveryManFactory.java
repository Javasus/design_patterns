package org.nosulkora.designPatterns.factory;

public class CarDeliveryManFactory implements DeliveryManFactory{
    @Override
    public Deliveryman createDeliveryMan() {
        return new CarDeliveryMan();
    }
}
