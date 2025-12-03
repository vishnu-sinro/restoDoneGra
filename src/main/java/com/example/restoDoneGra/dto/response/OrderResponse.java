package com.example.restoDoneGra.dto.response;

import com.example.restoDoneGra.entity.enums.DeliveryType;
import com.example.restoDoneGra.entity.enums.OrderStatus;
import com.example.restoDoneGra.entity.enums.PaymentMethod;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

/**
 * Response DTO for Order entity.
 * Contains complete order details with nested customer and items.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderResponse {

    private UUID id;
    private CustomerResponse customer; // Nested customer details
    private List<OrderItemResponse> items; // Nested order items

    // Pricing details
    private Double subtotal;
    private Double discountAmount;
    private Double taxAmount;
    private Double deliveryCharge;
    private Double totalAmount;

    // Order details
    private OrderStatus orderStatus;
    private PaymentMethod paymentMethod;
    private DeliveryType deliveryType;
    private String deliveryAddress;
    private String tableNumber;
    private Double deliveryDistance;
    private String specialInstructions;

    // Timestamps
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
