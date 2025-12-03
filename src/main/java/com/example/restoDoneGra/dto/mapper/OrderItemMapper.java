package com.example.restoDoneGra.dto.mapper;

import com.example.restoDoneGra.dto.response.OrderItemResponse;
import com.example.restoDoneGra.entity.OrderItem;

/**
 * Mapper class to convert between OrderItem entity and DTOs.
 */
public class OrderItemMapper {

    /**
     * Convert OrderItem entity to OrderItemResponse DTO.
     * Includes nested MenuItemResponse.
     *
     * @param orderItem OrderItem entity
     * @return OrderItemResponse DTO
     */
    public static OrderItemResponse toResponse(OrderItem orderItem) {
        if (orderItem == null) {
            return null;
        }

        return new OrderItemResponse(
                orderItem.getId(),
                MenuItemMapper.toResponse(orderItem.getMenuItem()), // Nested conversion
                orderItem.getQuantity(),
                orderItem.getPriceAtOrder(),
                orderItem.getSubtotal());
    }
}
