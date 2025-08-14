package org.nosulkora.designPatterns.generatingPatterns.builder;

public class familyCar extends CarBuilder{
    @Override
    void buildName() {
        car.setName("Family Car");
    }

    @Override
    void buildCarBody() {
        car.setCarBody(CarBody.WAGON);
    }

    @Override
    void buildPrice() {
        car.setPrice(50000);
    }
}
