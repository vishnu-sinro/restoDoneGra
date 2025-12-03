package com.example.restoDoneGra.entity;

import com.example.restoDoneGra.entity.enums.DeliveryType;
import com.example.restoDoneGra.entity.enums.OrderStatus;
import com.example.restoDoneGra.entity.enums.PaymentMethod;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Order entity representing a customer's order.
 * 
 * IMPORTANT FIXES:
 * 1. Uses UUID as primary key
 * 2. Correct @JoinColumn with "customer_id" (not "id")
 * 3. All enums use EnumType.STRING
 * 4. Uses @OneToMany for items relationship (not plain List)
 */
@Entity
@Table(name = "orders")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Order {

    @Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(name = "UUID", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(updatable = false, nullable = false)
    private UUID id;

    /**
     * FIXED: @JoinColumn should use "customer_id", not "id"
     * This creates a customer_id column in the orders table
     * that stores the UUID of the customer
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    /**
     * FIXED: Proper relationship mapping for order items
     * This is a One-to-Many relationship with OrderItem
     * cascade = ALL means save/delete items with order
     * orphanRemoval = true means delete items when removed from list
     */
    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<OrderItem> items = new ArrayList<>();

    // Pricing fields
    @Column(nullable = false)
    private Double subtotal = 0.0;

    @Column(nullable = false)
    private Double discountAmount = 0.0;

    @Column(nullable = false)
    private Double taxAmount = 0.0;

    @Column(nullable = false)
    private Double deliveryCharge = 0.0;

    @Column(nullable = false)
    private Double totalAmount = 0.0;

    /**
     * FIXED: Must specify EnumType.STRING
     * Without it, JPA uses ordinal (0, 1, 2) which breaks if you reorder enum
     * values
     */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OrderStatus orderStatus = OrderStatus.PENDING;

    @Enumerated(EnumType.STRING)
    @Column(name = "payment_method")
    private PaymentMethod paymentMethod;

    @Enumerated(EnumType.STRING)
    @Column(name = "delivery_type", nullable = false)
    private DeliveryType deliveryType;

    @Column(name = "delivery_address", length = 500)
    private String deliveryAddress;

    @Column(name = "table_number")
    private String tableNumber;

    @Column(name = "delivery_distance")
    private Double deliveryDistance;

    @Column(name = "special_instructions", length = 1000)
    private String specialInstructions;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // Helper methods for managing items
    public void addItem(OrderItem item) {
        items.add(item);
        item.setOrder(this);
    }

    public void removeItem(OrderItem item) {
        items.remove(item);
        item.setOrder(null);
    }

    // Business logic
    public void calculateSubtotal() {
        this.subtotal = items.stream()
                .mapToDouble(OrderItem::getSubtotal)
                .sum();
    }

    public void calculateTotal() {
        this.totalAmount = this.subtotal - this.discountAmount + this.taxAmount + this.deliveryCharge;
    }
}
