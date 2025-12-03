package com.example.restoDoneGra.entity.enums;

/**
 * Enum representing different categories of menu items.
 * This is an enum because we have a fixed set of food categories.
 */
public enum MenuCategory {
    PIZZA("Pizza"),
    BURGER("Burger"),
    DRINK("Drink"),
    DESSERT("Dessert"),
    APPETIZER("Appetizer"),
    MAIN_COURSE("Main Course");

    private final String displayName;

    MenuCategory(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
