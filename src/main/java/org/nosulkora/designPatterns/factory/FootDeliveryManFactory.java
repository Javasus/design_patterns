package org.nosulkora.designPatterns.factory;

public class FootDeliveryManFactory implements DeliveryManFactory{
    @Override
    public Deliveryman createDeliveryMan() {
        return new FootDeliveryGuy();
    }
}
