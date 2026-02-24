package org.thehartford.expenses.service;


// Dependent class bad practice
public class UPIPaymentService implements PaymentService{
    public void pay(double amount){
        System.out.println("Payment of Rs."+amount+" was made using UPI payment !!");
    }
}
