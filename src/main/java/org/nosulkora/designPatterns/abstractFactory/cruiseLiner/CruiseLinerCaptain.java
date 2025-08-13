package org.nosulkora.designPatterns.abstractFactory.cruiseLiner;

import org.nosulkora.designPatterns.abstractFactory.Captain;

public class CruiseLinerCaptain implements Captain {
    @Override
    public void leadShipCrew() {
        System.out.println("Руководоит командой круизного лайнера!");
    }
}
