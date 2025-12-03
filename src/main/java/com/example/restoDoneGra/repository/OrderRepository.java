package com.example.restoDoneGra.repository;

import com.example.restoDoneGra.entity.Order;
import com.example.restoDoneGra.entity.Customer;
import com.example.restoDoneGra.entity.enums.OrderStatus;
import com.example.restoDoneGra.entity.enums.DeliveryType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

/**
 * Repository for Order entity.
 * 
 * Provides methods to query orders by customer, status, date range, etc.
 */
@Repository
public interface OrderRepository extends JpaRepository<Order, UUID> {

    /**
     * Find all orders for a specific customer.
     * 
     * @param customer Customer entity
     * @return List of orders
     */
    List<Order> findByCustomer(Customer customer);

    /**
     * Find all orders for a customer by customer ID.
     * 
     * @param customerId Customer's UUID
     * @return List of orders
     */
    List<Order> findByCustomerId(UUID customerId);

    /**
     * Find orders by status.
     * Example: findByOrderStatus(OrderStatus.PENDING)
     * 
     * @param status Order status
     * @return List of orders with that status
     */
    List<Order> findByOrderStatus(OrderStatus status);

    /**
     * Find orders by customer and status.
     * 
     * @param customerId Customer's UUID
     * @param status     Order status
     * @return List of orders
     */
    List<Order> findByCustomerIdAndOrderStatus(UUID customerId, OrderStatus status);

    /**
     * Find orders by delivery type.
     * 
     * @param deliveryType Delivery type
     * @return List of orders
     */
    List<Order> findByDeliveryType(DeliveryType deliveryType);

    /**
     * Find orders created within a date range.
     * 
     * @param startDate Start date/time
     * @param endDate   End date/time
     * @return List of orders
     */
    List<Order> findByCreatedAtBetween(LocalDateTime startDate, LocalDateTime endDate);

    /**
     * Find orders for a customer ordered by creation date (newest first).
     * 
     * @param customerId Customer's UUID
     * @return List of orders sorted by date descending
     */
    List<Order> findByCustomerIdOrderByCreatedAtDesc(UUID customerId);

    /**
     * Find orders with total amount greater than specified value.
     * Custom JPQL query example.
     * 
     * @param minAmount Minimum total amount
     * @return List of orders
     */
    @Query("SELECT o FROM Order o WHERE o.totalAmount >= :minAmount")
    List<Order> findOrdersAboveAmount(@Param("minAmount") Double minAmount);

    /**
     * Count orders by status.
     * 
     * @param status Order status
     * @return Count of orders
     */
    Long countByOrderStatus(OrderStatus status);

    /**
     * Get total revenue (sum of all order totals).
     * Custom JPQL query.
     * 
     * @return Total revenue
     */
    @Query("SELECT SUM(o.totalAmount) FROM Order o WHERE o.orderStatus = 'DELIVERED'")
    Double getTotalRevenue();

    /**
     * Get total revenue for a specific customer.
     * 
     * @param customerId Customer's UUID
     * @return Total amount spent by customer
     */
    @Query("SELECT SUM(o.totalAmount) FROM Order o WHERE o.customer.id = :customerId AND o.orderStatus = 'DELIVERED'")
    Double getCustomerTotalSpent(@Param("customerId") UUID customerId);
}
