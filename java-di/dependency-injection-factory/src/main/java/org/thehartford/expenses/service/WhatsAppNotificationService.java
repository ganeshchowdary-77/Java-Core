package org.thehartford.expenses.service;

public class WhatsAppNotificationService implements NotificationService{
    @Override
    public void sendMessage(String msg) {
        System.out.println("Whatsapp Notification : "+msg);
    }
}
