package org.thehartford.expenses.service;

public class PhoneSMSNotification implements NotificationService{
    @Override
    public void sendMessage(String msg) {
        System.out.println("SMS Notification: "+msg);
    }
}
