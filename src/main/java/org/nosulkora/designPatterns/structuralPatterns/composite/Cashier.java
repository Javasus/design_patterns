package org.nosulkora.designPatterns.structuralPatterns.composite;

public class Cashier implements Salesperson {
    @Override
    public void sellGoods() {
        System.out.println("Кассир пробивает товары на кассе!");
    }
}
