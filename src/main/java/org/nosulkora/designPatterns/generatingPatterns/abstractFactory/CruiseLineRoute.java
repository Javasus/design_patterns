package org.nosulkora.designPatterns.generatingPatterns.abstractFactory;

import org.nosulkora.designPatterns.generatingPatterns.abstractFactory.cruiseLiner.CruiseLinerCrewFactory;

public class CruiseLineRoute {
    public static void main(String[] args) {
        ShipsCrewFactory shipsCrewFactory = new CruiseLinerCrewFactory();
        Captain captain = shipsCrewFactory.getCaptain();
        Navigator navigator = shipsCrewFactory.getNavigator();
        Sailor sailor = shipsCrewFactory.getSailor();

        System.out.println("Creating cruise liner route: ");
        captain.leadShipCrew();
        navigator.steersShip();
        sailor.cleansDeckShip();
    }
}
