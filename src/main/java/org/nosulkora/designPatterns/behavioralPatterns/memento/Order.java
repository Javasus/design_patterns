package org.nosulkora.designPatterns.behavioralPatterns.memento;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Order {
    private String version;
    private Date date;
    private List<String>  orderList = new ArrayList<>();

    public void setVersionAndDateAndOrderList(String version, List<String> orderList) {
        this.version = version;
        this.date = new Date();
        this.orderList = orderList;
    }

    public Save save() {
        return new Save(version, orderList);
    }

    public void load(Save save) {
        version = save.getVersion();
        date = save.getDate();
        orderList = save.getListOrder();
    }

    @Override
    public String toString() {
        String list = String.join(", ", orderList);
        return "Order" +
                "\nversion:'" + version +
                "\ndate:" + date +
                "\norderList:" + list;
    }
}
