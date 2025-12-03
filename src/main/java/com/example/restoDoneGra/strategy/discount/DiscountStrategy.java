package com.example.restoDoneGra.strategy.discount;

import com.example.restoDoneGra.entity.OrderItem;

import java.util.List;

/**
 * DiscountStrategy interface - Strategy Pattern
 * 
 * Defines the contract for all discount calculation strategies.
 * Each concrete strategy implements different discount logic.
 */
public interface DiscountStrategy {

    /**
     * Calculate discount amount based on subtotal and items.
     * 
     * @param subtotal Order subtotal before discount
     * @param items    List of order items (for item-specific discounts)
     * @return Discount amount
     */
    double calculateDiscount(double subtotal, List<OrderItem> items);

    /**
     * Get discount description.
     * 
     * @return Discount description
     */
    String getDiscountDescription();

    /**
     * Get discount type name.
     * 
     * @return Discount type name
     */
    String getDiscountType();
}
