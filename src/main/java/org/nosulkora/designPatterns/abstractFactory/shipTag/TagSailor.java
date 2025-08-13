package org.nosulkora.designPatterns.abstractFactory.shipTag;

import org.nosulkora.designPatterns.abstractFactory.Sailor;

public class TagSailor implements Sailor {
    @Override
    public void cleansDeckShip() {
        System.out.println("Моет палубу буксировщика!");
    }
}
