package org.nosulkora.designPatterns.behavioralPatterns.command;

public class DeliveryCommand implements Command {
    OrderBoard dataBase;

    public DeliveryCommand(OrderBoard dataBase) {
        this.dataBase = dataBase;
    }

    @Override
    public void execute() {
        dataBase.delivery();
    }
}
