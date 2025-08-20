package org.nosulkora.designPatterns.behavioralPatterns.command;

public class PapaJonesRunner {
    public static void main(String[] args) {
        DataBase dataBase = new DataBase();

        Deliverer deliverer = new Deliverer(
                new InsertCommand(dataBase),
                new UpdateCommand(dataBase),
                new SelectCommand(dataBase),
                new DeleteCommand(dataBase)
        );

        deliverer.insertOrder();
        deliverer.updateOrder();
        deliverer.selectOrder();
        deliverer.deleteOrder();
    }
}
