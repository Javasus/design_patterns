package org.nosulkora.designPatterns.behavioralPatterns.strategy;

public class Deliverer {
    Activity activity;

    public void setActivity(Activity activity) {
        this.activity = activity;
    }

    public void executeActivity() {
        activity.justDoIt();
    }
}
