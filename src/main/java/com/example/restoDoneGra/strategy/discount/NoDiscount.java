package com.example.restoDoneGra.strategy.discount;

import com.example.restoDoneGra.entity.OrderItem;

import java.util.List;

/**
 * NoDiscount - Concrete Strategy for no discount.
 * 
 * Default strategy when no discount is applied.
 */
public class NoDiscount implements DiscountStrategy {

    @Override
    public double calculateDiscount(double subtotal, List<OrderItem> items) {
        System.out.println("💰 NO DISCOUNT");
        System.out.println("Subtotal: ₹" + subtotal);
        System.out.println("Discount: ₹0");

        return 0.0;
    }

    @Override
    public String getDiscountDescription() {
        return "No discount applied";
    }

    @Override
    public String getDiscountType() {
        return "NONE";
    }
}
