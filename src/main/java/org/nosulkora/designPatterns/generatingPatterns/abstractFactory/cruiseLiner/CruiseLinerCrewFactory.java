package org.nosulkora.designPatterns.generatingPatterns.abstractFactory.cruiseLiner;

import org.nosulkora.designPatterns.generatingPatterns.abstractFactory.Captain;
import org.nosulkora.designPatterns.generatingPatterns.abstractFactory.Navigator;
import org.nosulkora.designPatterns.generatingPatterns.abstractFactory.Sailor;
import org.nosulkora.designPatterns.generatingPatterns.abstractFactory.ShipsCrewFactory;

public class CruiseLinerCrewFactory implements ShipsCrewFactory {
    @Override
    public Captain getCaptain() {
        return new CruiseLinerCaptain();
    }

    @Override
    public Navigator getNavigator() {
        return new CruiseLinerNavigator();
    }

    @Override
    public Sailor getSailor() {
        return new CruiseLinerSailor();
    }
}
