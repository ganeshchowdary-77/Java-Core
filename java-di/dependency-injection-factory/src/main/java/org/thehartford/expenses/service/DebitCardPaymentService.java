package org.thehartford.expenses.service;

public class DebitCardPaymentService implements PaymentService{
    @Override
    public void pay(double amount) {
        System.out.println("Payment of Rs."+amount+" was made using Debit Card payment !!");
    }
}
