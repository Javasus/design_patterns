package org.nosulkora.designPatterns.abstractFactory;

public interface ShipsCrewFactory {
    Captain getCaptain();
    Navigator getNavigator();
    Sailor getSailor();
}
