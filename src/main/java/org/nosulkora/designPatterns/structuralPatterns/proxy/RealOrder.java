package org.nosulkora.designPatterns.structuralPatterns.proxy;

public class RealOrder implements Order{
    private String url;

    public RealOrder(String url) {
        this.url = url;
        load();
    }

    public void load() {
        System.out.println("Посмотреть заказ можно по ссылке: - " + url + "...");
    }
    @Override
    public void run() {
        System.out.println("Просмотр заказа - " + url + "...");
    }
}
