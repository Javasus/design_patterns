package org.nosulkora.designPatterns.generatingPatterns.abstractFactory.cruiseLiner;

import org.nosulkora.designPatterns.generatingPatterns.abstractFactory.Navigator;

public class CruiseLinerNavigator implements Navigator {
    @Override
    public void steersShip() {
        System.out.println("Управляет круизным лайнером!");
    }
}
