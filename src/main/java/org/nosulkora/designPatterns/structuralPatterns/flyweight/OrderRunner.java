package org.nosulkora.designPatterns.structuralPatterns.flyweight;

import java.util.ArrayList;
import java.util.List;

public class OrderRunner {
    public static void main (String... args) {
        DelivererFactory factory = new DelivererFactory();
        List<Deliverer> deliverers = new ArrayList<>();

        deliverers.add(factory.getDelivererBySpecialty("ozon"));
        deliverers.add(factory.getDelivererBySpecialty("ozon"));
        deliverers.add(factory.getDelivererBySpecialty("ozon"));
        deliverers.add(factory.getDelivererBySpecialty("ozon"));
        deliverers.add(factory.getDelivererBySpecialty("pizza"));
        deliverers.add(factory.getDelivererBySpecialty("pizza"));
        deliverers.add(factory.getDelivererBySpecialty("pizza"));
        deliverers.add(factory.getDelivererBySpecialty("pizza"));
        deliverers.add(factory.getDelivererBySpecialty("pizza"));

        for (Deliverer deliverer : deliverers) {
            deliverer.deliveryOfGoods();
        }
    }
}
