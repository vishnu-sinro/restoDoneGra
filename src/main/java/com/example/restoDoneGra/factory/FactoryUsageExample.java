package com.example.restoDoneGra.factory;

import com.example.restoDoneGra.factory.notification.Notification;
import com.example.restoDoneGra.factory.notification.NotificationType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * Example demonstrating how to use the NotificationFactory.
 * 
 * Shows:
 * 1. Creating notifications using the factory
 * 2. Sending notifications
 * 3. Creating multiple notifications
 */
@Component
public class FactoryUsageExample {

    @Autowired
    private NotificationFactory notificationFactory;

    /**
     * Example 1: Send email notification
     */
    public void sendEmailNotification() {
        // Use factory to create email notification
        Notification notification = notificationFactory.createNotification(NotificationType.EMAIL);

        // Send the notification
        notification.send("customer@email.com", "Your order #12345 has been confirmed!");
    }

    /**
     * Example 2: Send SMS notification
     */
    public void sendSmsNotification() {
        // Use factory to create SMS notification
        Notification notification = notificationFactory.createNotification(NotificationType.SMS);

        // Send the notification
        notification.send("+91-9876543210", "Your order is out for delivery!");
    }

    /**
     * Example 3: Send push notification
     */
    public void sendPushNotification() {
        // Use factory to create push notification
        Notification notification = notificationFactory.createNotification(NotificationType.PUSH);

        // Send the notification
        notification.send("device-token-abc123", "Your order has been delivered!");
    }

    /**
     * Example 4: Send notification based on customer preference
     */
    public void sendNotificationByPreference(String customerPreference, String recipient, String message) {
        // Customer preference might come from database
        // Factory handles the creation based on preference
        Notification notification = notificationFactory.createNotification(customerPreference);
        notification.send(recipient, message);
    }

    /**
     * Example 5: Send same message via multiple channels
     */
    public void sendMultiChannelNotification() {
        String message = "Your order #12345 is ready for pickup!";

        // Create multiple notifications at once
        Notification[] notifications = notificationFactory.createNotifications(
                NotificationType.EMAIL,
                NotificationType.SMS,
                NotificationType.PUSH);

        // Send via all channels
        notifications[0].send("customer@email.com", message);
        notifications[1].send("+91-9876543210", message);
        notifications[2].send("device-token-abc123", message);
    }

    /**
     * Example 6: Polymorphic behavior
     */
    public void demonstratePolymorphism() {
        // All notifications implement the same interface
        // We can treat them uniformly
        Notification[] notifications = {
                notificationFactory.createNotification(NotificationType.EMAIL),
                notificationFactory.createNotification(NotificationType.SMS),
                notificationFactory.createNotification(NotificationType.PUSH)
        };

        String message = "Special offer: 20% off on your next order!";

        // Send via all channels using polymorphism
        for (Notification notification : notifications) {
            System.out.println("Sending via " + notification.getType());
            // Each notification type handles sending differently
            // But we use the same interface method
        }
    }

    /**
     * Example 7: Order lifecycle notifications
     */
    public void sendOrderLifecycleNotifications(String email, String phone) {
        // Order confirmed
        Notification emailNotif = notificationFactory.createNotification(NotificationType.EMAIL);
        emailNotif.send(email, "Order confirmed! Preparing your food...");

        // Order ready
        Notification smsNotif = notificationFactory.createNotification(NotificationType.SMS);
        smsNotif.send(phone, "Your order is ready for pickup!");

        // Order delivered
        Notification pushNotif = notificationFactory.createNotification(NotificationType.PUSH);
        pushNotif.send("device-token", "Order delivered! Enjoy your meal!");
    }
}
