package org.thehartford.expenses.service;

public class PaymentFactory {
    private static UPIPaymentService upi = new UPIPaymentService();
    private static CreditCardPaymentService cc = new CreditCardPaymentService();
    private static DebitCardPaymentService dc = new DebitCardPaymentService();

    public static PaymentService getPaymentService(int choice){
        switch (choice){
            case 1:
                return upi;

            case 2:
                return cc;

            case 3:
                return dc;

            default:
                System.out.println("Invalid choice");
        }
        return null;
    }
}
