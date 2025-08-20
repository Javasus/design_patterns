package org.nosulkora.designPatterns.structuralPatterns.flyweight;

public class PizzaDeliverer implements Deliverer{
    @Override
    public void deliveryOfGoods() {
        System.out.println("Доставщик ПАПАДЖОНС доставляет пицу покупателю!!!");
    }
}
