package org.nosulkora.designPatterns.generatingPatterns.builder;

public class BuildCarRunner {
    public static void main(String[] args) {
        Buyer buyer = new Buyer();

        buyer.setBuilder(new familyCar());
        Car car1 = buyer.buildCar();
        System.out.println(car1);

        buyer.setBuilder(new SportCar());
        Car car2 = buyer.buildCar();
        System.out.println(car2);

//        В этом примере не получается вручную пользоваться билдером.
    }
}
