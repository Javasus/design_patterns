package org.nosulkora.designPatterns.structuralPatterns.flyweight;

import java.util.HashMap;
import java.util.Map;

public class DelivererFactory {
    private static final Map<String, Deliverer> DELIVERERS = new HashMap<>();

    public Deliverer getDelivererBySpecialty(String specialty) {
        Deliverer deliverer = DELIVERERS.get(specialty);
        if (deliverer == null) {
            switch(specialty) {
                case "ozon" :
                    System.out.println("Вызываем курьера из ОЗОНА!");
                    deliverer = new OzonDeliverer();
                    break;
                case "pizza" :
                    System.out.println("Вызываем курьера их ПАПАДЖОНС!");
                    deliverer = new PizzaDeliverer();
                    break;
                default:
                    System.out.println("Такого курьера нет в списке!");
            }
            DELIVERERS.put(specialty, deliverer);
        }
        return deliverer;
    }
}
