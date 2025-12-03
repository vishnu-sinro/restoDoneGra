package com.example.restoDoneGra.factory.notification;

/**
 * Enum for notification types.
 * Used by NotificationFactory to determine which notification to create.
 */
public enum NotificationType {
    EMAIL("Email Notification"),
    SMS("SMS Notification"),
    PUSH("Push Notification");

    private final String displayName;

    NotificationType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
