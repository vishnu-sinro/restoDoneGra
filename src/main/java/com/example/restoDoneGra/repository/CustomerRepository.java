package com.example.restoDoneGra.repository;

import com.example.restoDoneGra.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

/**
 * Repository for Customer entity.
 * 
 * Spring Data JPA automatically provides:
 * - save(customer) - Create or update
 * - findById(id) - Find by ID
 * - findAll() - Get all customers
 * - deleteById(id) - Delete by ID
 * - count() - Count all customers
 * - existsById(id) - Check if exists
 * 
 * We add custom query methods below.
 */
@Repository
public interface CustomerRepository extends JpaRepository<Customer, UUID> {

    /**
     * Find customer by email address.
     * Spring Data JPA automatically implements this based on method name!
     * 
     * Method naming convention:
     * findBy + FieldName + (Optional: Condition)
     * 
     * @param email Customer's email
     * @return Optional containing customer if found
     */
    Optional<Customer> findByEmail(String email);

    /**
     * Find customer by phone number.
     * 
     * @param phone Customer's phone
     * @return Optional containing customer if found
     */
    Optional<Customer> findByPhone(String phone);

    /**
     * Check if customer exists with given email.
     * 
     * @param email Email to check
     * @return true if exists, false otherwise
     */
    boolean existsByEmail(String email);

    /**
     * Check if customer exists with given phone.
     * 
     * @param phone Phone to check
     * @return true if exists, false otherwise
     */
    boolean existsByPhone(String phone);
}
