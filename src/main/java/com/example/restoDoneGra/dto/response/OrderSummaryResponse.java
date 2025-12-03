package com.example.restoDoneGra.dto.response;

import com.example.restoDoneGra.entity.enums.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Lightweight response DTO for Order entity.
 * Used for listing orders without full details (e.g., order history).
 * Avoids nested objects for better performance.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderSummaryResponse {

    private UUID id;
    private String customerName; // Just the name, not full customer object
    private Integer itemCount; // Number of items in order
    private Double totalAmount;
    private OrderStatus orderStatus;
    private LocalDateTime createdAt;
}
