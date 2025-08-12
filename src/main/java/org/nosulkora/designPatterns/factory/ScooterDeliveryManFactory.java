package org.nosulkora.designPatterns.factory;

public class ScooterDeliveryManFactory implements DeliveryManFactory{
    @Override
    public Deliveryman createDeliveryMan() {
        return new ScooterDeliveryMan();
    }
}
