package com.example.restoDoneGra.strategy.delivery;

/**
 * DeliveryStrategy interface - Strategy Pattern
 * 
 * Defines the contract for all delivery handling strategies.
 * Each concrete strategy implements different delivery logic.
 */
public interface DeliveryStrategy {

    /**
     * Calculate delivery charge based on delivery type.
     * 
     * @return Delivery charge amount
     */
    double calculateDeliveryCharge();

    /**
     * Get delivery details/description.
     * 
     * @return Delivery details
     */
    String getDeliveryDetails();

    /**
     * Check if this delivery type requires address.
     * 
     * @return true if address required, false otherwise
     */
    boolean requiresAddress();

    /**
     * Get delivery type name.
     * 
     * @return Delivery type name
     */
    String getDeliveryType();
}
