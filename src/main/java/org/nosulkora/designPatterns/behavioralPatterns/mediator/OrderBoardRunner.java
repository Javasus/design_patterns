package org.nosulkora.designPatterns.behavioralPatterns.mediator;

public class OrderBoardRunner {
    public static void main(String[] args) {
        SimpleOrderApp simpleOrderApp = new SimpleOrderApp();

        User deliverer1 = new Deliverer(simpleOrderApp, "Roman - Ozon");
        User deliverer2 = new Deliverer(simpleOrderApp, "Eugen - Wildberries");

        User customer1 = new SimpleCustomer(simpleOrderApp, "Ivan");
        User customer2 = new SimpleCustomer(simpleOrderApp, "Anton");

        simpleOrderApp.addDelivererToOrderDesk(deliverer1);
        simpleOrderApp.addDelivererToOrderDesk(deliverer2);

        simpleOrderApp.addCustomerToOrderDesk(customer1);
        simpleOrderApp.addCustomerToOrderDesk(customer2);

        customer1.createOrder(new Order("Apple MacBook", "Доставка ноутбука Apple MacBook Pro 14"));


    }
}
