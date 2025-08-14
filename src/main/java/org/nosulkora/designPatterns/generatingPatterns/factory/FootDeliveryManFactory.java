package org.nosulkora.designPatterns.generatingPatterns.factory;

public class FootDeliveryManFactory implements DeliveryManFactory{
    @Override
    public Deliveryman createDeliveryMan() {
        return new FootDeliveryGuy();
    }
}
