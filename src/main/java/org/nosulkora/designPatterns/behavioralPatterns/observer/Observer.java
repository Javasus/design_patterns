package org.nosulkora.designPatterns.behavioralPatterns.observer;

import java.util.List;

public interface Observer {
    public void handleEvent(List<String> posts);
}
