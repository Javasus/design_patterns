package org.nosulkora.designPatterns.behavioralPatterns.memento;

public class OrderRepo {
    private Save save;

    public Save getSave() {
        return save;
    }

    public void setSave(Save save) {
        this.save = save;
    }
}
