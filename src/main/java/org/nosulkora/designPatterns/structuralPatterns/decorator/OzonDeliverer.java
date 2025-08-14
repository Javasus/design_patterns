package org.nosulkora.designPatterns.structuralPatterns.decorator;

public class OzonDeliverer implements Deliverer{
    @Override
    public String deliverOrder() {
        return "Доставляет посылки в ОЗОН";
    }
}
