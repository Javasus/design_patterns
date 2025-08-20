package org.nosulkora.designPatterns.behavioralPatterns.mediator;

public class Order {
    private String name;
    private String description;

    public Order(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return "Заказ: " + name + " Описание заказа - " + description;
    }
}
