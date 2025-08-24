package org.nosulkora.designPatterns.behavioralPatterns.command;

public class PapaJonesRunner {
    public static void main(String[] args) {
        OrderBoard dataBase = new OrderBoard();

        Deliverer deliverer = new Deliverer(
                new SearchCommand(dataBase),
                new ProcessingCommand(dataBase),
                new AssemblyCommand(dataBase),
                new DeliveryCommand(dataBase)
        );

        deliverer.searchOrder();
        deliverer.processingOrder();
        deliverer.assemblyOrder();
        deliverer.deliveryOrder();
    }
}
