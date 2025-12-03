package com.example.restoDoneGra.entity.enums;

/**
 * Enum representing different delivery options.
 * This is an enum because we offer a fixed set of delivery types.
 */
public enum DeliveryType {
    DINE_IN("Dine In"),
    TAKEAWAY("Takeaway"),
    HOME_DELIVERY("Home Delivery");

    private final String displayName;

    DeliveryType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    /**
     * Check if this delivery type requires an address
     */
    public boolean requiresAddress() {
        return this == HOME_DELIVERY;
    }

    /**
     * Check if this delivery type has delivery charges
     */
    public boolean hasDeliveryCharge() {
        return this == HOME_DELIVERY;
    }
}
