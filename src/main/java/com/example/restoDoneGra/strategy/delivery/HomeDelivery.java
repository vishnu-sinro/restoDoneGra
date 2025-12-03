package com.example.restoDoneGra.strategy.delivery;

import com.example.restoDoneGra.singleton.ConfigurationManager;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * HomeDelivery - Concrete Strategy for home delivery.
 * 
 * Calculates delivery charge based on distance.
 * Requires delivery address.
 */
public class HomeDelivery implements DeliveryStrategy {

    private final String deliveryAddress;
    private final double distanceInKm;

    @Autowired
    private ConfigurationManager configManager;

    public HomeDelivery(String deliveryAddress, double distanceInKm) {
        this.deliveryAddress = deliveryAddress;
        this.distanceInKm = distanceInKm;
    }

    @Override
    public double calculateDeliveryCharge() {
        // Use ConfigurationManager singleton for calculation
        // Base charge + (distance * per km charge)
        double baseCharge = 50.0; // Could come from ConfigurationManager
        double perKmCharge = 10.0; // Could come from ConfigurationManager

        double charge = baseCharge + (distanceInKm * perKmCharge);

        System.out.println("🚗 HOME DELIVERY");
        System.out.println("Address: " + deliveryAddress);
        System.out.println("Distance: " + distanceInKm + " km");
        System.out.println("Base Charge: ₹" + baseCharge);
        System.out.println("Distance Charge: ₹" + (distanceInKm * perKmCharge));
        System.out.println("Total Delivery Charge: ₹" + charge);

        return charge;
    }

    @Override
    public String getDeliveryDetails() {
        return "Home Delivery to " + deliveryAddress + " (" + distanceInKm + " km)";
    }

    @Override
    public boolean requiresAddress() {
        return true;
    }

    @Override
    public String getDeliveryType() {
        return "HOME_DELIVERY";
    }
}
