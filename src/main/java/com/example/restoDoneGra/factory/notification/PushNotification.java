package com.example.restoDoneGra.factory.notification;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * PushNotification - Concrete implementation of Notification.
 * 
 * Sends push notifications to mobile devices.
 * In a real application, this would integrate with FCM (Firebase Cloud
 * Messaging) or APNS.
 */
public class PushNotification implements Notification {

    private static final Logger logger = LoggerFactory.getLogger(PushNotification.class);

    @Override
    public void send(String recipient, String message) {
        // In real application, integrate with FCM/APNS
        logger.info("🔔 PUSH NOTIFICATION");
        logger.info("Device Token: {}", recipient);
        logger.info("Message: {}", message);
        logger.info("Status: Push notification sent successfully");

        // Simulated push notification
        System.out.println("═══════════════════════════════════════");
        System.out.println("🔔 PUSH NOTIFICATION SENT");
        System.out.println("Device: " + recipient);
        System.out.println("App: RestoDone");
        System.out.println("Title: Order Update");
        System.out.println("Message: " + message);
        System.out.println("═══════════════════════════════════════");
    }

    @Override
    public String getType() {
        return "PUSH";
    }
}
