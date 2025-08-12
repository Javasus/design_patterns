package org.nosulkora.designPatterns.factory;

public class ScooterDeliveryMan implements Deliveryman{
    @Override
    public void Delivery() {
        System.out.println("Доставляю посылку на электросамокате!!");
    }
}
