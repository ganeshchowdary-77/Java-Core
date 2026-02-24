package org.thehartford.expenses.service;

public class CreditCardPaymentService implements PaymentService{
    @Override
    public void pay(double amount) {
        System.out.println("Payment of Rs."+amount+" was made using Credit Card payment !!");
    }
}
