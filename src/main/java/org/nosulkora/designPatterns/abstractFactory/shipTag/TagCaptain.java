package org.nosulkora.designPatterns.abstractFactory.shipTag;

import org.nosulkora.designPatterns.abstractFactory.Captain;

public class TagCaptain implements Captain {
    @Override
    public void leadShipCrew() {
        System.out.println("Руководит командой буксировщика!");
    }
}
