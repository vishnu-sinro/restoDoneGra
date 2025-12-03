package com.example.restoDoneGra.dto.request;

import com.example.restoDoneGra.entity.enums.DeliveryType;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.UUID;

/**
 * Request DTO for creating a new order.
 * Contains customer ID, items, and delivery details.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateOrderRequest {

    @NotNull(message = "Customer ID is required")
    private UUID customerId;

    @NotEmpty(message = "Order must have at least one item")
    @Valid
    private List<AddOrderItemRequest> items;

    @NotNull(message = "Delivery type is required")
    private DeliveryType deliveryType;

    private String deliveryAddress; // Required if deliveryType = HOME_DELIVERY

    private String tableNumber; // Required if deliveryType = DINE_IN

    private Double deliveryDistance; // For HOME_DELIVERY

    private String specialInstructions;
}
