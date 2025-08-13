package org.nosulkora.designPatterns.builder;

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
