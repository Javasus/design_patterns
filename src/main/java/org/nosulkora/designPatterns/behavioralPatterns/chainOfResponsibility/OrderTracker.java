package org.nosulkora.designPatterns.behavioralPatterns.chainOfResponsibility;

public class OrderTracker {
    public static void main(String[] args) {
        Notifier reportNotifier = new SimpleReportNotifier(Priority.ROUTNE);
        Notifier telegrammNotifier = new TelegrammNotifier(Priority.IMPORTANT);
        Notifier smsNotifier = new SmsNotifier(Priority.ASAP);

        reportNotifier.setNextNotifier(telegrammNotifier);
        telegrammNotifier.setNextNotifier(smsNotifier);

        reportNotifier.notifyManager("Everything is OK", Priority.ROUTNE);
        reportNotifier.notifyManager("Something went wrong!", Priority.IMPORTANT);
        reportNotifier.notifyManager("Houston! we've had a problem!!!!", Priority.ASAP);

    }
}
