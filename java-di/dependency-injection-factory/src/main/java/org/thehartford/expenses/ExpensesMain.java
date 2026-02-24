package org.thehartford.expenses;

import org.thehartford.expenses.service.NotificationFactory;
import org.thehartford.expenses.service.NotificationService;
import org.thehartford.expenses.service.PaymentFactory;
import org.thehartford.expenses.service.PaymentService;

import java.util.Scanner;

public class ExpensesMain{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        for(;;) {
            System.out.println("1. UPI \n 2. Credit Card \n 3. Debit Card");
            int paymentChoice = in.nextInt();
            System.out.println("1. Email \n 2.Whatsapp \n 3.SMS ");
            int notificationChoice = in.nextInt();
            PaymentService paymentService = PaymentFactory.getPaymentService(paymentChoice);
            NotificationService notificationService = NotificationFactory.getNotificationService(notificationChoice);
            ExpenseManager em = new ExpenseManager(paymentService, notificationService);
            em.payRent(5000);
            em.payElectricityBill(450);
            em.rechargeMobile(250);
        }
    }
}