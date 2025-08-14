package org.nosulkora.designPatterns.generatingPatterns.abstractFactory;

public interface ShipsCrewFactory {
    Captain getCaptain();
    Navigator getNavigator();
    Sailor getSailor();
}
