package com.example.restoDoneGra.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.GenericGenerator;

import java.util.UUID;

/**
 * OrderItem entity - simplified version.
 * This is NECESSARY to track:
 * 1. Quantity (how many of each item)
 * 2. Price at time of order (menu prices change over time)
 * 3. Subtotal for each line item
 * 
 * Without this, you cannot store quantity or price history!
 */
@Entity
@Table(name = "order_items")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderItem {

    @Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(name = "UUID", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(updatable = false, nullable = false)
    private UUID id;

    /**
     * Link to the order this item belongs to
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false)
    private Order order;

    /**
     * Link to the menu item
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "menu_item_id", nullable = false)
    private MenuItem menuItem;

    /**
     * Quantity ordered
     */
    @Column(nullable = false)
    private Integer quantity;

    /**
     * Price at the time of order (snapshot)
     * This is crucial because menu prices can change
     */
    @Column(name = "price_at_order", nullable = false)
    private Double priceAtOrder;

    /**
     * Subtotal for this line item
     */
    @Column(nullable = false)
    private Double subtotal;

    // Helper method
    public void calculateSubtotal() {
        this.subtotal = this.quantity * this.priceAtOrder;
    }

    public void setMenuItemWithPrice(MenuItem menuItem) {
        this.menuItem = menuItem;
        this.priceAtOrder = menuItem.getPrice();
        calculateSubtotal();
    }
}
