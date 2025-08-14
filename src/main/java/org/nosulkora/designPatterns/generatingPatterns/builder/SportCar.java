package org.nosulkora.designPatterns.generatingPatterns.builder;

public class SportCar extends CarBuilder {
    @Override
    void buildName() {
        car.setName("Sport car!");
    }

    @Override
    void buildCarBody() {
        car.setCarBody(CarBody.COUPE);
    }

    @Override
    void buildPrice() {
        car.setPrice(100000);
    }
}
