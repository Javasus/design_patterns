package org.nosulkora.designPatterns.behavioralPatterns.command;

public class Deliverer {
    Command insert;
    Command update;
    Command select;
    Command delete;

    public Deliverer(Command insert, Command update, Command select, Command delete) {
        this.insert = insert;
        this.update = update;
        this.select = select;
        this.delete = delete;
    }

    public void insertOrder() {
        insert.execute();
    }

    public void updateOrder() {
        update.execute();
    }

    public void selectOrder() {
        select.execute();
    }

    public void deleteOrder() {
        delete.execute();
    }
}
