package com.example.restoDoneGra.factory.notification;

/**
 * Notification interface - defines the contract for all notification types.
 * 
 * This is the PRODUCT interface in Factory Pattern.
 * All concrete notification classes implement this interface.
 */
public interface Notification {

    /**
     * Send notification to recipient.
     * 
     * @param recipient Recipient identifier (email, phone, device token)
     * @param message   Message content
     */
    void send(String recipient, String message);

    /**
     * Get notification type.
     * 
     * @return Type of notification (EMAIL, SMS, PUSH)
     */
    String getType();
}
