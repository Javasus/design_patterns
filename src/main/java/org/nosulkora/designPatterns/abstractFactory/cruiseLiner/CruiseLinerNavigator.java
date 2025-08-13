package org.nosulkora.designPatterns.abstractFactory.cruiseLiner;

import org.nosulkora.designPatterns.abstractFactory.Navigator;

public class CruiseLinerNavigator implements Navigator {
    @Override
    public void steersShip() {
        System.out.println("Управляет круизным лайнером!");
    }
}
