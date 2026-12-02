package com.codewithkaybee.store;

public class StripePaymentService implements PaymentService {
    /** (non-Javadoc)
     * @see com.codewithkaybee.store.PaymentService#processPayment(double)
     */
    @Override
    public void processPayment(double amount){
        System.out.println("STRIPE");
        System.out.println("Amount:" + amount);
    }
}
