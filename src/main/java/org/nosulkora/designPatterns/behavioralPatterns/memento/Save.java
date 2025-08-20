package org.nosulkora.designPatterns.behavioralPatterns.memento;

import java.util.Date;
import java.util.List;

public class Save {
    private final String version;
    private final Date date;
    private final List<String> listOrder;

    public Save(String version, List<String> listOrder) {
        this.version = version;
        this.listOrder = listOrder;
        this.date = new Date();
    }

    public String getVersion() {
        return version;
    }

    public Date getDate() {
        return date;
    }

    public List<String> getListOrder() {
        return listOrder;
    }
}
