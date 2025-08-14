package org.nosulkora.designPatterns.generatingPatterns.abstractFactory.shipTag;

import org.nosulkora.designPatterns.generatingPatterns.abstractFactory.Captain;

public class TagCaptain implements Captain {
    @Override
    public void leadShipCrew() {
        System.out.println("Руководит командой буксировщика!");
    }
}
