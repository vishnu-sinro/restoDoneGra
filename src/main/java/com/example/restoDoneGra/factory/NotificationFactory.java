package com.example.restoDoneGra.factory;

import com.example.restoDoneGra.factory.notification.*;
import org.springframework.stereotype.Component;

/**
 * NotificationFactory - Factory Pattern Implementation
 * 
 * This is the FACTORY in Factory Pattern.
 * Responsible for creating different types of Notification objects.
 * 
 * Benefits:
 * 1. Encapsulates object creation logic
 * 2. Client doesn't need to know about concrete classes
 * 3. Easy to add new notification types
 * 4. Centralized creation logic
 * 
 * Pattern Type: Simple Factory (not a GoF pattern, but widely used)
 */
@Component
public class NotificationFactory {

    /**
     * Create notification based on type.
     * 
     * This is the factory method that creates and returns
     * the appropriate Notification implementation.
     * 
     * @param type Type of notification to create
     * @return Notification instance
     * @throws IllegalArgumentException if type is unknown
     */
    public Notification createNotification(NotificationType type) {
        switch (type) {
            case EMAIL:
                return new EmailNotification();

            case SMS:
                return new SmsNotification();

            case PUSH:
                return new PushNotification();

            default:
                throw new IllegalArgumentException("Unknown notification type: " + type);
        }
    }

    /**
     * Create notification based on string type.
     * Convenience method for when type comes as string (e.g., from API).
     * 
     * @param typeString Type as string ("EMAIL", "SMS", "PUSH")
     * @return Notification instance
     * @throws IllegalArgumentException if type is unknown
     */
    public Notification createNotification(String typeString) {
        try {
            NotificationType type = NotificationType.valueOf(typeString.toUpperCase());
            return createNotification(type);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Unknown notification type: " + typeString);
        }
    }

    /**
     * Create multiple notifications at once.
     * Useful for sending the same message via multiple channels.
     * 
     * @param types Array of notification types
     * @return Array of Notification instances
     */
    public Notification[] createNotifications(NotificationType... types) {
        Notification[] notifications = new Notification[types.length];
        for (int i = 0; i < types.length; i++) {
            notifications[i] = createNotification(types[i]);
        }
        return notifications;
    }
}
