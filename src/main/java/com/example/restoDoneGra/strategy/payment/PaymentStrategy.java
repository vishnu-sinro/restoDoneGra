package com.example.restoDoneGra.strategy.payment;

/**
 * PaymentStrategy interface - Strategy Pattern
 * 
 * Defines the contract for all payment processing strategies.
 * Each concrete strategy implements different payment logic.
 */
public interface PaymentStrategy {

    /**
     * Process payment for the given amount.
     * 
     * @param amount Amount to be paid
     * @return true if payment successful, false otherwise
     */
    boolean processPayment(double amount);

    /**
     * Get payment details/description.
     * 
     * @return Payment method details
     */
    String getPaymentDetails();

    /**
     * Get payment method name.
     * 
     * @return Payment method name
     */
    String getPaymentMethod();
}
