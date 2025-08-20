package org.nosulkora.designPatterns.behavioralPatterns.command;

public class DataBase {
    public void insert() {
        System.out.println("Вставка заказа...");
    }
    public void update() {
        System.out.println("Обновление заказа...");
    }
    public void select() {
        System.out.println("Выбор заказа...");
    }
    public void delete() {
        System.out.println("Удаление заказа...");
    }
}
