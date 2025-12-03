package com.example.restoDoneGra.strategy.payment;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * CardPayment - Concrete Strategy for card payments.
 * 
 * Processes credit/debit card payments through payment gateway.
 */
public class CardPayment implements PaymentStrategy {

    private static final Logger logger = LoggerFactory.getLogger(CardPayment.class);

    private final String cardNumber;
    private final String cardHolderName;
    private final String cvv;
    private final String expiryDate;

    public CardPayment(String cardNumber, String cardHolderName, String cvv, String expiryDate) {
        this.cardNumber = cardNumber;
        this.cardHolderName = cardHolderName;
        this.cvv = cvv;
        this.expiryDate = expiryDate;
    }

    @Override
    public boolean processPayment(double amount) {
        logger.info("Processing CARD payment of ₹{}", amount);

        // Simulate card validation
        if (!validateCard()) {
            logger.error("Card validation failed");
            return false;
        }

        // Simulate payment gateway processing
        System.out.println("═══════════════════════════════════════");
        System.out.println("💳 CARD PAYMENT");
        System.out.println("Amount: ₹" + amount);
        System.out.println("Card: **** **** **** " + cardNumber.substring(cardNumber.length() - 4));
        System.out.println("Holder: " + cardHolderName);
        System.out.println("Status: Contacting payment gateway...");
        System.out.println("Status: Payment processed successfully");
        System.out.println("Transaction ID: TXN" + System.currentTimeMillis());
        System.out.println("═══════════════════════════════════════");

        logger.info("Card payment successful");
        return true;
    }

    @Override
    public String getPaymentDetails() {
        return "Card payment - **** **** **** " + cardNumber.substring(cardNumber.length() - 4);
    }

    @Override
    public String getPaymentMethod() {
        return "CARD";
    }

    private boolean validateCard() {
        // Simulate card validation
        return cardNumber != null && cardNumber.length() >= 16
                && cvv != null && cvv.length() == 3;
    }
}
