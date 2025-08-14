package org.nosulkora.designPatterns.generatingPatterns.abstractFactory.shipTag;

import org.nosulkora.designPatterns.generatingPatterns.abstractFactory.Navigator;

public class TagNavigator implements Navigator {
    @Override
    public void steersShip() {
        System.out.println("Управляет буксировщиком!");
    }
}
