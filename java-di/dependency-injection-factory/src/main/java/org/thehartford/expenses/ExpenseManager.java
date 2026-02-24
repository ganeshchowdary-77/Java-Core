package org.thehartford.expenses;

import org.thehartford.expenses.service.NotificationService;
import org.thehartford.expenses.service.PaymentService;
import org.thehartford.expenses.service.UPIPaymentService;

public class ExpenseManager {

    // Tight coupling
    // UPIPaymentService upi = new UPIPaymentService();

    private PaymentService paymentService;
    // how to acheive loose coupling using dependency injection in java.
    // In dependency injection, the dependency is provided to dependent class
    // this can be acheived using constructor injection

    private NotificationService notificationService;

    public ExpenseManager(PaymentService paymentService, NotificationService notificationService){
        this.paymentService = paymentService;
        this.notificationService = notificationService;
    }

    public void setPaymentService(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    public void setNotificationService(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    public void payRent(double amount){
        notificationService.sendMessage("Alert!! Spent Amount Rs."+amount);
        paymentService.pay(amount);
    }

    public void rechargeMobile(double amount){
        notificationService.sendMessage("Alert!! Spent Amount Rs."+amount);
        paymentService.pay(amount);
    }

    public void payElectricityBill(double amount) {
        notificationService.sendMessage("Alert!! Spent Amount Rs."+amount);
        paymentService.pay(amount);
    }
}
