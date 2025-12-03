package com.example.restoDoneGra.factory.notification;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * SmsNotification - Concrete implementation of Notification.
 * 
 * Sends notifications via SMS.
 * In a real application, this would integrate with SMS gateway (Twilio, AWS
 * SNS).
 */
public class SmsNotification implements Notification {

    private static final Logger logger = LoggerFactory.getLogger(SmsNotification.class);

    @Override
    public void send(String recipient, String message) {
        // In real application, integrate with SMS gateway
        logger.info("📱 SMS NOTIFICATION");
        logger.info("To: {}", recipient);
        logger.info("Message: {}", message);
        logger.info("Status: SMS sent successfully");

        // Simulated SMS sending
        System.out.println("═══════════════════════════════════════");
        System.out.println("📱 SMS SENT");
        System.out.println("To: " + recipient);
        System.out.println("From: RestoDone");
        System.out.println("Message: " + message);
        System.out.println("═══════════════════════════════════════");
    }

    @Override
    public String getType() {
        return "SMS";
    }
}
