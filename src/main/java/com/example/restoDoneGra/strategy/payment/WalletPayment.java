package com.example.restoDoneGra.strategy.payment;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * WalletPayment - Concrete Strategy for digital wallet payments.
 * 
 * Processes payments through digital wallets (Paytm, PhonePe, etc.).
 */
public class WalletPayment implements PaymentStrategy {

    private static final Logger logger = LoggerFactory.getLogger(WalletPayment.class);

    private final String walletId;
    private double walletBalance; // Simulated wallet balance

    public WalletPayment(String walletId) {
        this.walletId = walletId;
        this.walletBalance = 5000.0; // Simulated balance
    }

    @Override
    public boolean processPayment(double amount) {
        logger.info("Processing WALLET payment of ₹{}", amount);

        // Check wallet balance
        if (walletBalance < amount) {
            logger.error("Insufficient wallet balance");
            System.out.println("═══════════════════════════════════════");
            System.out.println("💰 WALLET PAYMENT FAILED");
            System.out.println("Amount: ₹" + amount);
            System.out.println("Wallet Balance: ₹" + walletBalance);
            System.out.println("Status: Insufficient balance");
            System.out.println("═══════════════════════════════════════");
            return false;
        }

        // Deduct amount from wallet
        walletBalance -= amount;

        System.out.println("═══════════════════════════════════════");
        System.out.println("💰 WALLET PAYMENT");
        System.out.println("Amount: ₹" + amount);
        System.out.println("Wallet ID: " + walletId);
        System.out.println("Previous Balance: ₹" + (walletBalance + amount));
        System.out.println("Amount Deducted: ₹" + amount);
        System.out.println("New Balance: ₹" + walletBalance);
        System.out.println("Status: Payment successful");
        System.out.println("═══════════════════════════════════════");

        logger.info("Wallet payment successful");
        return true;
    }

    @Override
    public String getPaymentDetails() {
        return "Wallet payment - " + walletId + " (Balance: ₹" + walletBalance + ")";
    }

    @Override
    public String getPaymentMethod() {
        return "WALLET";
    }
}
