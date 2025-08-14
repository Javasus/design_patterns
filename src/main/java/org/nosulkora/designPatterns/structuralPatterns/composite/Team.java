package org.nosulkora.designPatterns.structuralPatterns.composite;

import java.util.ArrayList;
import java.util.List;

public class Team {
    private List<Salesperson> salespersonList = new ArrayList<>();

    public void addSalesperson (Salesperson salesperson) {
        salespersonList.add(salesperson);
    }

    public void removeSalesperson (Salesperson salesperson) {
        salespersonList.remove(salesperson);
    }

    public void createTeam() {
        System.out.println("Создаём команду магазина...");
        for (Salesperson salesperson : salespersonList) {
            salesperson.sellGoods();
        }
    }
}
