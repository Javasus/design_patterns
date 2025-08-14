package org.nosulkora.designPatterns.generatingPatterns.abstractFactory;

import org.nosulkora.designPatterns.generatingPatterns.abstractFactory.shipTag.TagCrewFactory;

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
