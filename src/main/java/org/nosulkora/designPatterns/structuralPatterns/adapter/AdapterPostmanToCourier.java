package org.nosulkora.designPatterns.structuralPatterns.adapter;

public class AdapterPostmanToCourier extends Postman implements Courier{
    @Override
    public void receives() {
        receivesLetters();
    }

    @Override
    public void processed() {
        processesLetters();
    }

    @Override
    public void collects() {
        collectsLetters();
    }

    @Override
    public void delivers() {
        deliversLetters();
    }
}
