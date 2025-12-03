package com.example.restoDoneGra.strategy.delivery;

/**
 * DineInDelivery - Concrete Strategy for dine-in orders.
 * 
 * No delivery charge.
 * Requires table number instead of address.
 */
public class DineInDelivery implements DeliveryStrategy {

    private final String tableNumber;

    public DineInDelivery(String tableNumber) {
        this.tableNumber = tableNumber;
    }

    @Override
    public double calculateDeliveryCharge() {
        System.out.println("🍽️ DINE-IN");
        System.out.println("Table Number: " + tableNumber);
        System.out.println("Delivery Charge: ₹0 (Dine-in)");

        return 0.0; // No delivery charge for dine-in
    }

    @Override
    public String getDeliveryDetails() {
        return "Dine-in at Table " + tableNumber;
    }

    @Override
    public boolean requiresAddress() {
        return false; // Dine-in doesn't need address
    }

    @Override
    public String getDeliveryType() {
        return "DINE_IN";
    }
}
