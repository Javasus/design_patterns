package org.nosulkora.designPatterns.behavioralPatterns.command;

public class SearchCommand implements Command {
    OrderBoard dataBase;

    public SearchCommand(OrderBoard dataBase) {
        this.dataBase = dataBase;
    }

    @Override
    public void execute() {
        dataBase.search();
    }
}
