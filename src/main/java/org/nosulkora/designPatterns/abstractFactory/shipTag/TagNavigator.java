package org.nosulkora.designPatterns.abstractFactory.shipTag;

import org.nosulkora.designPatterns.abstractFactory.Navigator;

public class TagNavigator implements Navigator {
    @Override
    public void steersShip() {
        System.out.println("Управляет буксировщиком!");
    }
}
