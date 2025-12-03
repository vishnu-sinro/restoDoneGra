package com.example.restoDoneGra.singleton;

import org.springframework.stereotype.Component;

/**
 * ConfigurationManager - Singleton Pattern Implementation
 * 
 * This is a Singleton because:
 * - We need ONE source of truth for application configuration
 * - Configuration values are the same across the entire application
 * - No need for multiple instances
 * 
 * Spring Boot Implementation:
 * - @Component makes this a Spring-managed singleton
 * - Spring ensures only one instance exists
 * - Can be injected anywhere using @Autowired
 */
@Component
public class ConfigurationManager {

    // Restaurant Configuration Constants
    private static final double TAX_RATE = 0.05; // 5% GST
    private static final double BASE_DELIVERY_CHARGE = 50.0; // ₹50 base charge
    private static final double PER_KM_DELIVERY_CHARGE = 10.0; // ₹10 per km
    private static final double MIN_ORDER_AMOUNT = 100.0; // Minimum ₹100
    private static final String RESTAURANT_NAME = "RestoDone";
    private static final String RESTAURANT_PHONE = "1800-123-4567";
    private static final String RESTAURANT_EMAIL = "support@restodone.com";

    /**
     * Get tax rate for order calculations.
     * 
     * @return Tax rate (0.05 = 5%)
     */
    public double getTaxRate() {
        return TAX_RATE;
    }

    /**
     * Get base delivery charge (flat fee).
     * 
     * @return Base delivery charge in rupees
     */
    public double getBaseDeliveryCharge() {
        return BASE_DELIVERY_CHARGE;
    }

    /**
     * Get per-kilometer delivery charge.
     * 
     * @return Charge per km in rupees
     */
    public double getPerKmDeliveryCharge() {
        return PER_KM_DELIVERY_CHARGE;
    }

    /**
     * Get minimum order amount.
     * 
     * @return Minimum order amount in rupees
     */
    public double getMinOrderAmount() {
        return MIN_ORDER_AMOUNT;
    }

    /**
     * Get restaurant name.
     * 
     * @return Restaurant name
     */
    public String getRestaurantName() {
        return RESTAURANT_NAME;
    }

    /**
     * Get restaurant phone number.
     * 
     * @return Restaurant phone
     */
    public String getRestaurantPhone() {
        return RESTAURANT_PHONE;
    }

    /**
     * Get restaurant email.
     * 
     * @return Restaurant email
     */
    public String getRestaurantEmail() {
        return RESTAURANT_EMAIL;
    }

    /**
     * Calculate tax amount for given subtotal.
     * 
     * @param subtotal Order subtotal
     * @return Tax amount
     */
    public double calculateTax(double subtotal) {
        return subtotal * TAX_RATE;
    }

    /**
     * Calculate delivery charge based on distance.
     * 
     * @param distanceInKm Distance in kilometers
     * @return Total delivery charge
     */
    public double calculateDeliveryCharge(double distanceInKm) {
        return BASE_DELIVERY_CHARGE + (distanceInKm * PER_KM_DELIVERY_CHARGE);
    }

    /**
     * Check if order amount meets minimum requirement.
     * 
     * @param amount Order amount
     * @return true if meets minimum, false otherwise
     */
    public boolean meetsMinimumOrder(double amount) {
        return amount >= MIN_ORDER_AMOUNT;
    }
}
