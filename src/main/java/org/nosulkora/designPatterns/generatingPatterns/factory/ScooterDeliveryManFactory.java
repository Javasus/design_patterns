package org.nosulkora.designPatterns.generatingPatterns.factory;

public class ScooterDeliveryManFactory implements DeliveryManFactory{
    @Override
    public Deliveryman createDeliveryMan() {
        return new ScooterDeliveryMan();
    }
}
