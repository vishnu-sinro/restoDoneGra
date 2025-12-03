package com.example.restoDoneGra.dto.mapper;

import com.example.restoDoneGra.dto.request.CreateMenuItemRequest;
import com.example.restoDoneGra.dto.response.MenuItemResponse;
import com.example.restoDoneGra.entity.MenuItem;

/**
 * Mapper class to convert between MenuItem entity and DTOs.
 */
public class MenuItemMapper {

    /**
     * Convert MenuItem entity to MenuItemResponse DTO.
     *
     * @param menuItem MenuItem entity
     * @return MenuItemResponse DTO
     */
    public static MenuItemResponse toResponse(MenuItem menuItem) {
        if (menuItem == null) {
            return null;
        }

        return new MenuItemResponse(
                menuItem.getId(),
                menuItem.getName(),
                menuItem.getDescription(),
                menuItem.getPrice(),
                menuItem.getCategory(),
                menuItem.getAvailable(),
                menuItem.getCreatedAt());
    }

    /**
     * Convert CreateMenuItemRequest DTO to MenuItem entity.
     *
     * @param request CreateMenuItemRequest DTO
     * @return MenuItem entity (not saved yet)
     */
    public static MenuItem toEntity(CreateMenuItemRequest request) {
        if (request == null) {
            return null;
        }

        MenuItem menuItem = new MenuItem();
        menuItem.setName(request.getName());
        menuItem.setDescription(request.getDescription());
        menuItem.setPrice(request.getPrice());
        menuItem.setCategory(request.getCategory());
        menuItem.setAvailable(request.getAvailable() != null ? request.getAvailable() : true);

        return menuItem;
    }

    /**
     * Update existing MenuItem entity with data from request.
     *
     * @param menuItem Existing menu item entity
     * @param request  Update request
     */
    public static void updateEntity(MenuItem menuItem, CreateMenuItemRequest request) {
        if (menuItem == null || request == null) {
            return;
        }

        menuItem.setName(request.getName());
        menuItem.setDescription(request.getDescription());
        menuItem.setPrice(request.getPrice());
        menuItem.setCategory(request.getCategory());
        if (request.getAvailable() != null) {
            menuItem.setAvailable(request.getAvailable());
        }
    }
}
