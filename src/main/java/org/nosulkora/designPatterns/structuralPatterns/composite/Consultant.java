package org.nosulkora.designPatterns.structuralPatterns.composite;

public class Consultant implements Salesperson {
    @Override
    public void sellGoods() {
        System.out.println("Консультант консультирует покупателей!!!");
    }
}
