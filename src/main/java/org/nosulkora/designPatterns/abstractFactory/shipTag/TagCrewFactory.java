package org.nosulkora.designPatterns.abstractFactory.shipTag;

import org.nosulkora.designPatterns.abstractFactory.Captain;
import org.nosulkora.designPatterns.abstractFactory.Navigator;
import org.nosulkora.designPatterns.abstractFactory.Sailor;
import org.nosulkora.designPatterns.abstractFactory.ShipsCrewFactory;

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
