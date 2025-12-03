package com.example.restoDoneGra.entity.enums;

/**
 * Enum representing the lifecycle status of an order.
 * This is an enum because orders follow a fixed workflow.
 */
public enum OrderStatus {
    PENDING("Order received, awaiting confirmation"),
    CONFIRMED("Order confirmed, payment pending"),
    PAID("Payment successful"),
    PREPARING("Order is being prepared"),
    READY("Order is ready"),
    OUT_FOR_DELIVERY("Order is out for delivery"),
    DELIVERED("Order delivered successfully"),
    CANCELLED("Order cancelled");

    private final String description;

    OrderStatus(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    /**
     * Check if order can be cancelled in this status
     */
    public boolean canBeCancelled() {
        return this == PENDING || this == CONFIRMED;
    }

    /**
     * Check if order can be modified in this status
     */
    public boolean canBeModified() {
        return this == PENDING;
    }
}
