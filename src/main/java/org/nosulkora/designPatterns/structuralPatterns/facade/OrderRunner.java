package org.nosulkora.designPatterns.structuralPatterns.facade;

public class OrderRunner {
    public static void main(String[] args) {
        WorkFlow workFlow = new WorkFlow();
        workFlow.deliveryOfGoods();
    }
}
