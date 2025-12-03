package com.example.restoDoneGra.dto.mapper;

import com.example.restoDoneGra.dto.response.OrderResponse;
import com.example.restoDoneGra.dto.response.OrderSummaryResponse;
import com.example.restoDoneGra.entity.Order;

import java.util.stream.Collectors;

/**
 * Mapper class to convert between Order entity and DTOs.
 */
public class OrderMapper {

    /**
     * Convert Order entity to OrderResponse DTO.
     * Includes nested CustomerResponse and OrderItemResponse list.
     *
     * @param order Order entity
     * @return OrderResponse DTO
     */
    public static OrderResponse toResponse(Order order) {
        if (order == null) {
            return null;
        }

        return new OrderResponse(
                order.getId(),
                CustomerMapper.toResponse(order.getCustomer()), // Nested customer
                order.getItems().stream()
                        .map(OrderItemMapper::toResponse) // Nested order items
                        .collect(Collectors.toList()),
                order.getSubtotal(),
                order.getDiscountAmount(),
                order.getTaxAmount(),
                order.getDeliveryCharge(),
                order.getTotalAmount(),
                order.getOrderStatus(),
                order.getPaymentMethod(),
                order.getDeliveryType(),
                order.getDeliveryAddress(),
                order.getTableNumber(),
                order.getDeliveryDistance(),
                order.getSpecialInstructions(),
                order.getCreatedAt(),
                order.getUpdatedAt());
    }

    /**
     * Convert Order entity to OrderSummaryResponse DTO.
     * Lightweight version without nested objects.
     *
     * @param order Order entity
     * @return OrderSummaryResponse DTO
     */
    public static OrderSummaryResponse toSummaryResponse(Order order) {
        if (order == null) {
            return null;
        }

        return new OrderSummaryResponse(
                order.getId(),
                order.getCustomer().getName(), // Just the name, not full object
                order.getItems().size(), // Item count
                order.getTotalAmount(),
                order.getOrderStatus(),
                order.getCreatedAt());
    }
}
