package org.nosulkora.designPatterns.generatingPatterns.abstractFactory.cruiseLiner;

import org.nosulkora.designPatterns.generatingPatterns.abstractFactory.Sailor;

public class CruiseLinerSailor implements Sailor {
    @Override
    public void cleansDeckShip() {
        System.out.println("Моет палубу круизного лайнера!");
    }
}
