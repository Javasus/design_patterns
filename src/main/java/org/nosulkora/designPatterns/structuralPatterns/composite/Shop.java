package org.nosulkora.designPatterns.structuralPatterns.composite;

public class Shop {
    public static void main(String[] args) {
        Team team = new Team();

        Salesperson cashier = new Cashier();
        Salesperson firstConsultant = new Consultant();
        Salesperson secondConsultant = new Consultant();

        team.addSalesperson(cashier);
        team.addSalesperson(firstConsultant);
        team.addSalesperson(secondConsultant);

        team.createTeam();

    }
}
