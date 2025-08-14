package org.nosulkora.designPatterns.structuralPatterns.adapter;

public class Postman {
    public void receivesLetters() {
        System.out.println("Почтальён получает письма!");
    }

    public void processesLetters() {
        System.out.println("Почтальён обрабатывает письма!");
    }

    public void collectsLetters() {
        System.out.println("Почтальён отправляет письма!");
    }

    public void deliversLetters() {
        System.out.println("Почтальён доставляет письма!");
    }
}
