package org.nosulkora.designPatterns.structuralPatterns.decorator;

public class ManagerDeliverer extends DelivererDecorator{

    public ManagerDeliverer(Deliverer deliverer) {
        super(deliverer);
    }

    public String orderManagement() {
        return "  Управление заказами!";
    }

    @Override
    public String deliverOrder() {
        return super.deliverOrder() + orderManagement();
    }
}
