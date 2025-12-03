package com.example.restoDoneGra.dto.response;

import com.example.restoDoneGra.entity.enums.MenuCategory;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Response DTO for MenuItem entity.
 * Contains menu item details for display.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MenuItemResponse {

    private UUID id;
    private String name;
    private String description;
    private Double price;
    private MenuCategory category;
    private Boolean available;
    private LocalDateTime createdAt;
}
