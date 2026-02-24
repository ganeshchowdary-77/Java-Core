package org.thehartford.expenses.service;

public class NotificationFactory {
    private static EmailNotificationService email = new EmailNotificationService();
    private static WhatsAppNotificationService wtsp = new WhatsAppNotificationService();
    private static PhoneSMSNotification sms = new PhoneSMSNotification();

    public static NotificationService getNotificationService(int choice){
        switch (choice){
            case 1:
                return email;
            case 2:
                return wtsp;
            case 3:
                return sms;
            default:
                System.out.println("invalid choice");
        }
        return null;
    }
}
