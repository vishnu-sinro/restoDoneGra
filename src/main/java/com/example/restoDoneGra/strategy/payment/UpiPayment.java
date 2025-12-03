package com.example.restoDoneGra.strategy.payment;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * UpiPayment - Concrete Strategy for UPI payments.
 * 
 * Processes payments through UPI (Unified Payments Interface).
 */
public class UpiPayment implements PaymentStrategy {

    private static final Logger logger = LoggerFactory.getLogger(UpiPayment.class);

    private final String upiId;

    public UpiPayment(String upiId) {
        this.upiId = upiId;
    }

    @Override
    public boolean processPayment(double amount) {
        logger.info("Processing UPI payment of ₹{}", amount);

        // Simulate UPI validation
        if (!validateUpiId()) {
            logger.error("Invalid UPI ID");
            return false;
        }

        // Simulate UPI payment processing
        System.out.println("═══════════════════════════════════════");
        System.out.println("📱 UPI PAYMENT");
        System.out.println("Amount: ₹" + amount);
        System.out.println("UPI ID: " + upiId);
        System.out.println("Status: Generating payment request...");
        System.out.println("Status: Waiting for approval on UPI app...");
        System.out.println("Status: Payment approved");
        System.out.println("Status: Payment successful");
        System.out.println("UPI Ref: UPI" + System.currentTimeMillis());
        System.out.println("═══════════════════════════════════════");

        logger.info("UPI payment successful");
        return true;
    }

    @Override
    public String getPaymentDetails() {
        return "UPI payment - " + upiId;
    }

    @Override
    public String getPaymentMethod() {
        return "UPI";
    }

    private boolean validateUpiId() {
        // Simulate UPI ID validation
        return upiId != null && upiId.contains("@");
    }
}
