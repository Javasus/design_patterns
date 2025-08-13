package org.nosulkora.designPatterns.abstractFactory;

import org.nosulkora.designPatterns.abstractFactory.shipTag.TagCaptain;
import org.nosulkora.designPatterns.abstractFactory.shipTag.TagCrewFactory;
import org.nosulkora.designPatterns.abstractFactory.shipTag.TagNavigator;
import org.nosulkora.designPatterns.abstractFactory.shipTag.TagSailor;

public class TagRoute {
    public static void main(String[] args) {
        ShipsCrewFactory shipsCrewFactory = new TagCrewFactory();
        Captain captain = shipsCrewFactory.getCaptain();
        Navigator navigator = shipsCrewFactory.getNavigator();
        Sailor sailor = shipsCrewFactory.getSailor();

        System.out.println("Creating Tag route: ");
        captain.leadShipCrew();
        navigator.steersShip();
        sailor.cleansDeckShip();
    }
}
