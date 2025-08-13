package org.nosulkora.designPatterns.abstractFactory.cruiseLiner;

import org.nosulkora.designPatterns.abstractFactory.Captain;
import org.nosulkora.designPatterns.abstractFactory.Navigator;
import org.nosulkora.designPatterns.abstractFactory.Sailor;
import org.nosulkora.designPatterns.abstractFactory.ShipsCrewFactory;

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
