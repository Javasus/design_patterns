package org.nosulkora.designPatterns.generatingPatterns.abstractFactory.shipTag;

import org.nosulkora.designPatterns.generatingPatterns.abstractFactory.Sailor;

public class TagSailor implements Sailor {
    @Override
    public void cleansDeckShip() {
        System.out.println("Моет палубу буксировщика!");
    }
}
