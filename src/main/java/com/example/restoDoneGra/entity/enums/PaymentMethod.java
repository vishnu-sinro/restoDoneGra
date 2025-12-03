package com.example.restoDoneGra.entity.enums;

/**
 * Enum representing supported payment methods.
 * This is an enum because we support a fixed set of payment options.
 */
public enum PaymentMethod {
    CASH("Cash Payment"),
    CARD("Credit/Debit Card"),
    UPI("UPI Payment"),
    WALLET("Digital Wallet");

    private final String displayName;

    PaymentMethod(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    /**
     * Check if this payment method requires online processing
     */
    public boolean requiresOnlineProcessing() {
        return this != CASH;
    }
}
