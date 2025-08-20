package org.nosulkora.designPatterns.behavioralPatterns.chainOfResponsibility;

public class TelegrammNotifier extends Notifier{

    public TelegrammNotifier(int priority) {
        super(priority);
    }

    @Override
    public void write(String message) {
        System.out.println("Sending telegramm notification: " + message);
    }
}
