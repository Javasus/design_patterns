package org.nosulkora.designPatterns.behavioralPatterns.state;

public class DelivererDay {
    public static void main(String[] args) {
        Activity activity = new OrderSearch();
        Deliverer deliverer = new Deliverer();

        deliverer.setActivity(activity);

        for (int i = 0; i < 10; i++) {
            deliverer.justDoIt();
            deliverer.changeActivity();
        }
    }
}
