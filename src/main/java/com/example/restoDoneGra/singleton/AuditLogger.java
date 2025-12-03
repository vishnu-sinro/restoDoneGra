package com.example.restoDoneGra.singleton;

import com.example.restoDoneGra.entity.enums.OrderStatus;
import com.example.restoDoneGra.entity.enums.PaymentMethod;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

/**
 * AuditLogger - Singleton Pattern Implementation
 * 
 * This is a Singleton because:
 * - We need ONE centralized logging instance
 * - All audit logs should go through the same logger
 * - Ensures consistent logging format and destination
 * 
 * Spring Boot Implementation:
 * - @Component makes this a Spring-managed singleton
 * - Uses SLF4J for actual logging
 * - Can be injected anywhere using @Autowired
 */
@Component
public class AuditLogger {

    private static final Logger logger = LoggerFactory.getLogger(AuditLogger.class);
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    /**
     * Log customer registration.
     */
    public void logCustomerRegistered(UUID customerId, String email) {
        logger.info("[CUSTOMER] Registered - ID: {}, Email: {}, Time: {}",
                customerId, email, getCurrentTimestamp());
    }

    /**
     * Log menu item creation.
     */
    public void logMenuItemCreated(UUID menuItemId, String name, Double price) {
        logger.info("[MENU] Item created - ID: {}, Name: {}, Price: ₹{}, Time: {}",
                menuItemId, name, price, getCurrentTimestamp());
    }

    /**
     * Log menu item update.
     */
    public void logMenuItemUpdated(UUID menuItemId, String name) {
        logger.info("[MENU] Item updated - ID: {}, Name: {}, Time: {}",
                menuItemId, name, getCurrentTimestamp());
    }

    /**
     * Log order creation.
     */
    public void logOrderCreated(UUID orderId, UUID customerId, Double totalAmount) {
        logger.info("[ORDER] Created - ID: {}, Customer: {}, Total: ₹{}, Time: {}",
                orderId, customerId, totalAmount, getCurrentTimestamp());
    }

    /**
     * Log order status change.
     */
    public void logOrderStatusChanged(UUID orderId, OrderStatus fromStatus, OrderStatus toStatus) {
        logger.info("[ORDER] Status changed - ID: {}, From: {} → To: {}, Time: {}",
                orderId, fromStatus, toStatus, getCurrentTimestamp());
    }

    /**
     * Log payment processing.
     */
    public void logPaymentProcessed(UUID orderId, PaymentMethod paymentMethod, Double amount, boolean success) {
        if (success) {
            logger.info("[PAYMENT] Processed successfully - Order: {}, Method: {}, Amount: ₹{}, Time: {}",
                    orderId, paymentMethod, amount, getCurrentTimestamp());
        } else {
            logger.warn("[PAYMENT] Failed - Order: {}, Method: {}, Amount: ₹{}, Time: {}",
                    orderId, paymentMethod, amount, getCurrentTimestamp());
        }
    }

    /**
     * Log order cancellation.
     */
    public void logOrderCancelled(UUID orderId, String reason) {
        logger.warn("[ORDER] Cancelled - ID: {}, Reason: {}, Time: {}",
                orderId, reason, getCurrentTimestamp());
    }

    /**
     * Log order item added.
     */
    public void logOrderItemAdded(UUID orderId, UUID menuItemId, Integer quantity) {
        logger.info("[ORDER] Item added - Order: {}, MenuItem: {}, Quantity: {}, Time: {}",
                orderId, menuItemId, quantity, getCurrentTimestamp());
    }

    /**
     * Log order item removed.
     */
    public void logOrderItemRemoved(UUID orderId, UUID orderItemId) {
        logger.info("[ORDER] Item removed - Order: {}, OrderItem: {}, Time: {}",
                orderId, orderItemId, getCurrentTimestamp());
    }

    /**
     * Log discount applied.
     */
    public void logDiscountApplied(UUID orderId, Double discountAmount, String discountType) {
        logger.info("[ORDER] Discount applied - Order: {}, Type: {}, Amount: ₹{}, Time: {}",
                orderId, discountType, discountAmount, getCurrentTimestamp());
    }

    /**
     * Log error.
     */
    public void logError(String operation, String errorMessage) {
        logger.error("[ERROR] Operation: {}, Message: {}, Time: {}",
                operation, errorMessage, getCurrentTimestamp());
    }

    /**
     * Log error with exception.
     */
    public void logError(String operation, Exception exception) {
        logger.error("[ERROR] Operation: {}, Exception: {}, Time: {}",
                operation, exception.getMessage(), getCurrentTimestamp(), exception);
    }

    /**
     * Get current timestamp as formatted string.
     */
    private String getCurrentTimestamp() {
        return LocalDateTime.now().format(formatter);
    }
}
