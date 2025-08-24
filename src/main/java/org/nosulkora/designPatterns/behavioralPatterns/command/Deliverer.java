package org.nosulkora.designPatterns.behavioralPatterns.command;

public class Deliverer {
    Command search;
    Command processing;
    Command assembly;
    Command delivery;

    public Deliverer(Command insert, Command update, Command select, Command delete) {
        this.search = insert;
        this.processing = update;
        this.assembly = select;
        this.delivery = delete;
    }

    public void searchOrder() {
        search.execute();
    }

    public void processingOrder() {
        processing.execute();
    }

    public void assemblyOrder() {
        assembly.execute();
    }

    public void deliveryOrder() {
        delivery.execute();
    }
}
