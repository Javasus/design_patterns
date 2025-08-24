package org.nosulkora.designPatterns.behavioralPatterns.command;

public class ProcessingCommand implements Command {
    OrderBoard dataBase;

    public ProcessingCommand(OrderBoard dataBase) {
        this.dataBase = dataBase;
    }

    @Override
    public void execute() {
        dataBase.processing();
    }
}
