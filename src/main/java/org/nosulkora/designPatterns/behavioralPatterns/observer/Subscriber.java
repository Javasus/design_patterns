package org.nosulkora.designPatterns.behavioralPatterns.observer;

import java.util.List;

public class Subscriber implements Observer {
    private String name;

    public Subscriber(String name) {
        this.name = name;
    }

    @Override
    public void handleEvent(List<String> posts) {
        System.out.println("Дорогой "  + name + "\n у нас есть изменений в постах на которые вы подписаны!\n "
                + posts +
                "\n=====================================================================\n");
    }
}
