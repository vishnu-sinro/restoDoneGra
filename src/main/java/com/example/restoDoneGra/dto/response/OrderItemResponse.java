package com.example.restoDoneGra.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

/**
 * Response DTO for OrderItem entity.
 * Represents a single line item in an order.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderItemResponse {

    private UUID id;
    private MenuItemResponse menuItem; // Nested menu item details
    private Integer quantity;
    private Double priceAtOrder; // Price at the time of order
    private Double subtotal;
}
