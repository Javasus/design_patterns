package org.nosulkora.designPatterns.generatingPatterns.factory;

public class ProgramRun {
    public static void main(String[] args) {
        DeliveryManFactory factory = createFactoryByKey("car");
        Deliveryman deliveryMan = factory.createDeliveryMan();
        deliveryMan.Delivery();
    }

    static DeliveryManFactory createFactoryByKey(String key) {
        if (key.equalsIgnoreCase("foot")) {
            return new FootDeliveryManFactory();
        } else if (key.equalsIgnoreCase("scooter")) {
            return new ScooterDeliveryManFactory();
        } else if (key.equalsIgnoreCase("car")){
            return new CarDeliveryManFactory();
        } else {
            throw new RuntimeException(key + " - такого вида доставки нет!");
        }
    }
}
