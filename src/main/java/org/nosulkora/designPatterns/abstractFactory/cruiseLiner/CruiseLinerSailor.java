package org.nosulkora.designPatterns.abstractFactory.cruiseLiner;

import org.nosulkora.designPatterns.abstractFactory.Sailor;

public class CruiseLinerSailor implements Sailor {
    @Override
    public void cleansDeckShip() {
        System.out.println("Моет палубу круизного лайнера!");
    }
}
