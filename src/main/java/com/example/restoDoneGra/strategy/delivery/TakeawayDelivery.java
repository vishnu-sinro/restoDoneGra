package com.example.restoDoneGra.strategy.delivery;

/**
 * TakeawayDelivery - Concrete Strategy for takeaway orders.
 * 
 * No delivery charge.
 * Customer picks up the order.
 */
public class TakeawayDelivery implements DeliveryStrategy {

    private final String pickupTime;

    public TakeawayDelivery(String pickupTime) {
        this.pickupTime = pickupTime;
    }

    @Override
    public double calculateDeliveryCharge() {
        System.out.println("🛍️ TAKEAWAY");
        System.out.println("Pickup Time: " + pickupTime);
        System.out.println("Delivery Charge: ₹0 (Self pickup)");

        return 0.0; // No delivery charge for takeaway
    }

    @Override
    public String getDeliveryDetails() {
        return "Takeaway - Pickup at " + pickupTime;
    }

    @Override
    public boolean requiresAddress() {
        return false; // Takeaway doesn't need address
    }

    @Override
    public String getDeliveryType() {
        return "TAKEAWAY";
    }
}
