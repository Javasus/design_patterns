package org.nosulkora.designPatterns.behavioralPatterns.memento;

import java.util.List;

public class SaveOrderRunner {
    public static void main(String[] args) {
        Order order = new Order();
        OrderRepo orderRepo = new OrderRepo();

        System.out.println("Создаем новый заказ. Версия 1.0 \n");
        order.setVersionAndDateAndOrderList("Версия 1.0", List.of("Колбаса", "Сыр", "Сметана", "Хлеб"));

        System.out.println(order+ "\n");

        System.out.println("Сохраняем текущий заказ в базе\n");
        orderRepo.setSave(order.save());

        System.out.println("Обновляем заказ до версии 1.1");
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Заказчик добавляет новые позиции в заказ!\n");

        order.setVersionAndDateAndOrderList("Версия 1.1", List.of("Колбаса", "Сыр", "Сметана", "Хлеб", "Вино"));
        System.out.println(order + "\n");

        System.out.println("Заказчик передумал добавлять новые позиции!\n");
        System.out.println("Пользователь возвращется к заказу версии 1.0\n");

        order.load(orderRepo.getSave());
        System.out.println("Заказ после возвращения к версии 1.0: \n");
        System.out.println(order);



    }


}
