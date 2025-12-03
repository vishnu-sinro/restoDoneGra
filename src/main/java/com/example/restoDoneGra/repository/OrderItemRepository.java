package com.example.restoDoneGra.repository;

import com.example.restoDoneGra.entity.OrderItem;
import com.example.restoDoneGra.entity.Order;
import com.example.restoDoneGra.entity.MenuItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

/**
 * Repository for OrderItem entity.
 * 
 * Provides methods to query order items by order, menu item, etc.
 */
@Repository
public interface OrderItemRepository extends JpaRepository<OrderItem, UUID> {

    /**
     * Find all items in a specific order.
     * 
     * @param order Order entity
     * @return List of order items
     */
    List<OrderItem> findByOrder(Order order);

    /**
     * Find all items in an order by order ID.
     * 
     * @param orderId Order's UUID
     * @return List of order items
     */
    List<OrderItem> findByOrderId(UUID orderId);

    /**
     * Find all order items that reference a specific menu item.
     * Useful for analytics: "How many times was this item ordered?"
     * 
     * @param menuItem MenuItem entity
     * @return List of order items
     */
    List<OrderItem> findByMenuItem(MenuItem menuItem);

    /**
     * Find all order items for a specific menu item by ID.
     * 
     * @param menuItemId MenuItem's UUID
     * @return List of order items
     */
    List<OrderItem> findByMenuItemId(UUID menuItemId);

    /**
     * Get total quantity sold for a specific menu item.
     * Custom JPQL query for analytics.
     * 
     * @param menuItemId MenuItem's UUID
     * @return Total quantity sold
     */
    @Query("SELECT SUM(oi.quantity) FROM OrderItem oi WHERE oi.menuItem.id = :menuItemId")
    Long getTotalQuantitySoldForMenuItem(@Param("menuItemId") UUID menuItemId);

    /**
     * Get most popular menu items (by quantity sold).
     * Returns menu item IDs and their total quantities, ordered by quantity
     * descending.
     * 
     * @param limit Number of top items to return
     * @return List of Object arrays [menuItemId, totalQuantity]
     */
    @Query("SELECT oi.menuItem.id, SUM(oi.quantity) as total FROM OrderItem oi " +
            "GROUP BY oi.menuItem.id ORDER BY total DESC")
    List<Object[]> getMostPopularItems();
}
