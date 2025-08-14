package org.nosulkora.designPatterns.structuralPatterns.bridge;

public class PizzaDeliverer implements Deliverer{

    @Override
    public void deliverOrder() {
        System.out.println("Доставщик пиццы доставляет пиццу!!!");
    }
}
