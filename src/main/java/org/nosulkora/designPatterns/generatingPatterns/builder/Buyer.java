package org.nosulkora.designPatterns.generatingPatterns.builder;

public class Buyer {
    CarBuilder builder;

    public void setBuilder(CarBuilder builder) {
        this.builder = builder;
    }

    Car buildCar() {
        builder.createCar();
        builder.buildName();
        builder.buildCarBody();
        builder.buildPrice();
        Car car = builder.getCar();
        return car;
    }
}
