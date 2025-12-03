package com.example.restoDoneGra.singleton;

import com.example.restoDoneGra.entity.enums.OrderStatus;
import com.example.restoDoneGra.entity.enums.PaymentMethod;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.UUID;

/**
 * Example demonstrating how to use the Singleton classes.
 * 
 * This class shows:
 * 1. How Spring injects the same singleton instance everywhere
 * 2. How to use ConfigurationManager for calculations
 * 3. How to use AuditLogger for logging events
 */
@Component
public class SingletonUsageExample {

    // Spring injects the SAME ConfigurationManager instance everywhere
    @Autowired
    private ConfigurationManager configManager;

    // Spring injects the SAME AuditLogger instance everywhere
    @Autowired
    private AuditLogger auditLogger;

    /**
     * Example: Calculate order totals using ConfigurationManager
     */
    public void calculateOrderTotals() {
        double subtotal = 500.0;
        double distance = 5.0; // 5 km

        // Use singleton to calculate tax
        double tax = configManager.calculateTax(subtotal);
        System.out.println("Tax (5%): ₹" + tax); // ₹25

        // Use singleton to calculate delivery charge
        double deliveryCharge = configManager.calculateDeliveryCharge(distance);
        System.out.println("Delivery: ₹" + deliveryCharge); // ₹50 + (5 * ₹10) = ₹100

        // Check minimum order
        if (!configManager.meetsMinimumOrder(subtotal)) {
            System.out.println("Order below minimum of ₹" + configManager.getMinOrderAmount());
        }

        double total = subtotal + tax + deliveryCharge;
        System.out.println("Total: ₹" + total); // ₹625
    }

    /**
     * Example: Log order lifecycle using AuditLogger
     */
    public void logOrderLifecycle() {
        UUID customerId = UUID.randomUUID();
        UUID orderId = UUID.randomUUID();
        UUID menuItemId = UUID.randomUUID();

        // Log customer registration
        auditLogger.logCustomerRegistered(customerId, "john@email.com");

        // Log order creation
        auditLogger.logOrderCreated(orderId, customerId, 625.0);

        // Log item added to order
        auditLogger.logOrderItemAdded(orderId, menuItemId, 2);

        // Log discount applied
        auditLogger.logDiscountApplied(orderId, 50.0, "PERCENTAGE_10");

        // Log status changes
        auditLogger.logOrderStatusChanged(orderId, OrderStatus.PENDING, OrderStatus.CONFIRMED);
        auditLogger.logOrderStatusChanged(orderId, OrderStatus.CONFIRMED, OrderStatus.PREPARING);

        // Log payment
        auditLogger.logPaymentProcessed(orderId, PaymentMethod.CARD, 575.0, true);

        // Log final status
        auditLogger.logOrderStatusChanged(orderId, OrderStatus.PREPARING, OrderStatus.DELIVERED);
    }

    /**
     * Example: Error logging
     */
    public void logError() {
        try {
            // Some operation that might fail
            throw new RuntimeException("Payment gateway timeout");
        } catch (Exception e) {
            auditLogger.logError("ProcessPayment", e);
        }
    }

    /**
     * Demonstrate that the same instance is used everywhere.
     */
    public void demonstrateSingletonBehavior() {
        // Get tax rate
        double taxRate1 = configManager.getTaxRate();

        // Even if we inject ConfigurationManager in another service,
        // it's the SAME instance, so we get the SAME tax rate
        double taxRate2 = configManager.getTaxRate();

        System.out.println("Tax rate 1: " + taxRate1); // 0.05
        System.out.println("Tax rate 2: " + taxRate2); // 0.05
        System.out.println("Same instance? " + (taxRate1 == taxRate2)); // true

        // The configManager object is the SAME across the entire application!
    }
}
