package org.nosulkora.designPatterns.structuralPatterns.adapter;

public class deliverRunner {
    public static void main(String[] args) {
        Courier courier = new AdapterPostmanToCourier();

        courier.receives();
        courier.processed();
        courier.collects();
        courier.delivers();
    }
}
