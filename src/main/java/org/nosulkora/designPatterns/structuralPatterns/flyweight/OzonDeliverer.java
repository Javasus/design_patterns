package org.nosulkora.designPatterns.structuralPatterns.flyweight;

public class OzonDeliverer implements Deliverer{
    @Override
    public void deliveryOfGoods() {
        System.out.println("Доставщик ОЗОН оставляет посылки в пункт выдачи!!!");
    }
}
