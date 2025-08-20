package org.nosulkora.designPatterns.behavioralPatterns.mediator;

public class SimpleCustomer implements User {
    private OrderBoard orderDesk;
    private String name;

    public SimpleCustomer(OrderBoard orderDesk, String name) {
        this.orderDesk = orderDesk;
        this.name = name;
    }

    public OrderBoard getOrderDesk() {
        return orderDesk;
    }

    public void setOrderDesk(OrderBoard orderDesk) {
        this.orderDesk = orderDesk;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public void createOrder(Order order) {
        orderDesk.addOrder(order, this);
    }

    @Override
    public void getOrder(Order order) {
        System.out.println(this.name + " receiving order " + order);
    }

    @Override
    public String toString() {
        return  name;
    }
}
