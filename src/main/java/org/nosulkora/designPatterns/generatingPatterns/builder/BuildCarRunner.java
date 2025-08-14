package org.nosulkora.designPatterns.generatingPatterns.builder;

public class BuildCarRunner {
    public static void main(String[] args) {
        Buyer buyer = new Buyer();

        buyer.setBuilder(new familyCar());
        Car car1 = buyer.buildCar();

        System.out.println(car1);
    }
}
