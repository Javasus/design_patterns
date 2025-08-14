package org.nosulkora.designPatterns.structuralPatterns.bridge;

public class OzonDeliverer implements Deliverer{

    @Override
    public void deliverOrder() {
        System.out.println("ОЗОН доставщик доставляет посылки в пункты выдачи ОЗОН!!!");
    }
}
