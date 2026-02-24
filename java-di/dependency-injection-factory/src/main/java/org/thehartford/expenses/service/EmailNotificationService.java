package org.thehartford.expenses.service;

public class EmailNotificationService implements NotificationService{
    @Override
    public void sendMessage(String msg) {
        System.out.println("Email Notification : "+msg);
    }
}
