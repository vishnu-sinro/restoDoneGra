package com.example.restoDoneGra.repository;

import com.example.restoDoneGra.entity.MenuItem;
import com.example.restoDoneGra.entity.enums.MenuCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

/**
 * Repository for MenuItem entity.
 * 
 * Provides methods to query menu items by category, availability, etc.
 */
@Repository
public interface MenuItemRepository extends JpaRepository<MenuItem, UUID> {

    /**
     * Find all menu items by category.
     * Example: findByCategory(MenuCategory.PIZZA)
     * 
     * @param category Menu category
     * @return List of menu items in that category
     */
    List<MenuItem> findByCategory(MenuCategory category);

    /**
     * Find all available menu items.
     * 
     * @param available true for available items, false for unavailable
     * @return List of menu items
     */
    List<MenuItem> findByAvailable(Boolean available);

    /**
     * Find available menu items by category.
     * Combines two conditions: category AND available
     * 
     * @param category  Menu category
     * @param available Availability status
     * @return List of menu items
     */
    List<MenuItem> findByCategoryAndAvailable(MenuCategory category, Boolean available);

    /**
     * Find menu items by name containing a search term (case-insensitive).
     * Example: findByNameContainingIgnoreCase("pizza") finds "Margherita Pizza",
     * "Pepperoni Pizza"
     * 
     * @param name Search term
     * @return List of matching menu items
     */
    List<MenuItem> findByNameContainingIgnoreCase(String name);

    /**
     * Find menu items within a price range.
     * Custom JPQL query example.
     * 
     * @param minPrice Minimum price
     * @param maxPrice Maximum price
     * @return List of menu items in price range
     */
    @Query("SELECT m FROM MenuItem m WHERE m.price BETWEEN :minPrice AND :maxPrice AND m.available = true")
    List<MenuItem> findByPriceRange(@Param("minPrice") Double minPrice, @Param("maxPrice") Double maxPrice);

    /**
     * Find all available items ordered by price ascending.
     * 
     * @return List of available menu items sorted by price
     */
    List<MenuItem> findByAvailableTrueOrderByPriceAsc();
}
