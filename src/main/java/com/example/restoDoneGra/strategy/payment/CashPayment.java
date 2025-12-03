package com.example.restoDoneGra.strategy.payment;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * CashPayment - Concrete Strategy for cash payments.
 * 
 * No online processing needed, just records the transaction.
 */
public class CashPayment implements PaymentStrategy {

    private static final Logger logger = LoggerFactory.getLogger(CashPayment.class);

    @Override
    public boolean processPayment(double amount) {
        logger.info("Processing CASH payment of ₹{}", amount);

        // Cash payment logic - no online processing needed
        System.out.println("═══════════════════════════════════════");
        System.out.println("💵 CASH PAYMENT");
        System.out.println("Amount: ₹" + amount);
        System.out.println("Status: Payment recorded");
        System.out.println("Note: Please collect cash on delivery/pickup");
        System.out.println("═══════════════════════════════════════");

        return true; // Cash payment always succeeds (collected later)
    }

    @Override
    public String getPaymentDetails() {
        return "Cash payment - to be collected on delivery/pickup";
    }

    @Override
    public String getPaymentMethod() {
        return "CASH";
    }
}
