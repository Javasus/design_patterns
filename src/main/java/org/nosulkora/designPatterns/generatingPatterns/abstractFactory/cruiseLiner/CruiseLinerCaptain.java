package org.nosulkora.designPatterns.generatingPatterns.abstractFactory.cruiseLiner;

import org.nosulkora.designPatterns.generatingPatterns.abstractFactory.Captain;

public class CruiseLinerCaptain implements Captain {
    @Override
    public void leadShipCrew() {
        System.out.println("Руководоит командой круизного лайнера!");
    }
}
