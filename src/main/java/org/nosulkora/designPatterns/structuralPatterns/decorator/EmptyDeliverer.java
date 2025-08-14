package org.nosulkora.designPatterns.structuralPatterns.decorator;

public class EmptyDeliverer extends DelivererDecorator{
    public EmptyDeliverer(Deliverer deliverer) {
        super(deliverer);
    }

    public String rideToScooter() {
        return "Доставщик доставаляет заказ на самокате! ";
    }

    @Override
    public String deliverOrder() {
        return super.deliverOrder() + rideToScooter();
    }
}
