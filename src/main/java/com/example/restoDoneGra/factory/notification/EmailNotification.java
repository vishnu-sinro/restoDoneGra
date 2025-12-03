package com.example.restoDoneGra.factory.notification;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * EmailNotification - Concrete implementation of Notification.
 * 
 * Sends notifications via email.
 * In a real application, this would integrate with SMTP server or email service
 * (SendGrid, AWS SES).
 */
public class EmailNotification implements Notification {

    private static final Logger logger = LoggerFactory.getLogger(EmailNotification.class);

    @Override
    public void send(String recipient, String message) {
        // In real application, integrate with email service
        logger.info("📧 EMAIL NOTIFICATION");
        logger.info("To: {}", recipient);
        logger.info("Subject: RestoDone Order Update");
        logger.info("Message: {}", message);
        logger.info("Status: Email sent successfully");

        // Simulated email sending
        System.out.println("═══════════════════════════════════════");
        System.out.println("📧 EMAIL SENT");
        System.out.println("To: " + recipient);
        System.out.println("From: noreply@restodone.com");
        System.out.println("Subject: RestoDone Order Update");
        System.out.println("Message: " + message);
        System.out.println("═══════════════════════════════════════");
    }

    @Override
    public String getType() {
        return "EMAIL";
    }
}
