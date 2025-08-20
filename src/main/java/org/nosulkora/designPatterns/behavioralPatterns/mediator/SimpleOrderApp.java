package org.nosulkora.designPatterns.behavioralPatterns.mediator;

import java.util.ArrayList;
import java.util.List;

public class SimpleOrderApp implements OrderBoard {
    private List<User> deliverers = new ArrayList<>();
    private List<User> customers = new ArrayList<>();

    public void addDelivererToOrderDesk(User deliverer) {
        this.deliverers.add(deliverer);
    }

    public void addCustomerToOrderDesk (User customer) {
        this.customers.add(customer);
    }

    @Override
    public void addOrder(Order order, User user) {
        for (User deliverer : deliverers) {
                deliverer.getOrder(order);
        }

        for (User customer : customers) {
            if(customer != user) {
                System.out.println(customer.toString() + " Посмотри, пользователь " + user.toString() + " заказал - " + order);
            }
        }
    }
}
