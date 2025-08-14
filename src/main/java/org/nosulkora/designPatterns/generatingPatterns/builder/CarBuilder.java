package org.nosulkora.designPatterns.generatingPatterns.builder;

public abstract class CarBuilder {
    Car car;

    void createCar() {
        car = new Car();
    }

    abstract void buildName();
    abstract void buildCarBody();
    abstract void buildPrice();

    Car getCar(){
        return car;
    }
}
