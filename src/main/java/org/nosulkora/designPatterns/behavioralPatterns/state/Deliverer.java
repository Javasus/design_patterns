package org.nosulkora.designPatterns.behavioralPatterns.state;

public class Deliverer {
    Activity activity;

    public void setActivity(Activity activity) {
        this.activity = activity;
    }

    public void changeActivity() {
        if (activity instanceof OrderSearch) {
            setActivity(new OrderAssembly());
        } else if (activity instanceof OrderAssembly) {
            setActivity(new OrderDelivery());
        } else if (activity instanceof OrderDelivery) {
            setActivity(new ReceivePaymentForOrder());
        } else if (activity instanceof ReceivePaymentForOrder) {
            setActivity(new OrderSearch());
        }
    }

    public void justDoIt() {
        activity.justDoIt();
    }
}
