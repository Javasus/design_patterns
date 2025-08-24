package org.nosulkora.designPatterns.behavioralPatterns.command;

public class AssemblyCommand implements Command {
    OrderBoard dataBase;

    public AssemblyCommand(OrderBoard dataBase) {
        this.dataBase = dataBase;
    }

    @Override
    public void execute() {
        dataBase.assembly();
    }
}
