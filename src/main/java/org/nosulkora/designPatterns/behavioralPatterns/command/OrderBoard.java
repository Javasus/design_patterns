package org.nosulkora.designPatterns.behavioralPatterns.command;

public class OrderBoard {
    public void search() {
        System.out.println("Поиск заказа...");
    }
    public void processing() {
        System.out.println("Обработка заказа...");
    }
    public void assembly() {
        System.out.println("Сборка заказа...");
    }
    public void delivery() {
        System.out.println("Доставка заказа...");
    }
}
