package org.nosulkora.designPatterns.generatingPatterns.abstractFactory.shipTag;

import org.nosulkora.designPatterns.generatingPatterns.abstractFactory.Captain;
import org.nosulkora.designPatterns.generatingPatterns.abstractFactory.Navigator;
import org.nosulkora.designPatterns.generatingPatterns.abstractFactory.Sailor;
import org.nosulkora.designPatterns.generatingPatterns.abstractFactory.ShipsCrewFactory;

public class TagCrewFactory implements ShipsCrewFactory {
    @Override
    public Captain getCaptain() {
        return new TagCaptain();
    }

    @Override
    public Navigator getNavigator() {
        return new TagNavigator();
    }

    @Override
    public Sailor getSailor() {
        return new TagSailor();
    }
}
