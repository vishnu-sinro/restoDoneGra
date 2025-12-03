package com.example.restoDoneGra.strategy.discount;

import com.example.restoDoneGra.entity.OrderItem;

import java.util.List;

/**
 * PercentageDiscount - Concrete Strategy for percentage-based discounts.
 * 
 * Applies a percentage discount on the subtotal.
 * Example: 10% off, 20% off
 */
public class PercentageDiscount implements DiscountStrategy {

    private final double percentage; // e.g., 10 for 10%

    public PercentageDiscount(double percentage) {
        this.percentage = percentage;
    }

    @Override
    public double calculateDiscount(double subtotal, List<OrderItem> items) {
        double discountAmount = subtotal * (percentage / 100.0);

        System.out.println("💰 PERCENTAGE DISCOUNT");
        System.out.println("Subtotal: ₹" + subtotal);
        System.out.println("Discount: " + percentage + "%");
        System.out.println("Discount Amount: ₹" + discountAmount);

        return discountAmount;
    }

    @Override
    public String getDiscountDescription() {
        return percentage + "% off on total";
    }

    @Override
    public String getDiscountType() {
        return "PERCENTAGE_" + (int) percentage;
    }
}
