package com.example.restoDoneGra.strategy.discount;

import com.example.restoDoneGra.entity.OrderItem;

import java.util.List;

/**
 * FixedAmountDiscount - Concrete Strategy for fixed amount discounts.
 * 
 * Applies a fixed amount discount.
 * Example: ₹50 off, ₹100 off
 */
public class FixedAmountDiscount implements DiscountStrategy {

    private final double discountAmount;

    public FixedAmountDiscount(double discountAmount) {
        this.discountAmount = discountAmount;
    }

    @Override
    public double calculateDiscount(double subtotal, List<OrderItem> items) {
        // Don't give more discount than the subtotal
        double actualDiscount = Math.min(discountAmount, subtotal);

        System.out.println("💰 FIXED AMOUNT DISCOUNT");
        System.out.println("Subtotal: ₹" + subtotal);
        System.out.println("Discount: ₹" + discountAmount);
        System.out.println("Actual Discount: ₹" + actualDiscount);

        return actualDiscount;
    }

    @Override
    public String getDiscountDescription() {
        return "₹" + discountAmount + " off";
    }

    @Override
    public String getDiscountType() {
        return "FIXED_" + (int) discountAmount;
    }
}
