package org.nosulkora.designPatterns.structuralPatterns.proxy;

public class OrderRunner {
    public static void main(String[] args) {
        Order order = new ProxyOrder("https://www.papadjons.com/order/85264");

        order.run();
    }
}
