package com.example.restoDoneGra.dto.mapper;

import com.example.restoDoneGra.dto.request.CreateCustomerRequest;
import com.example.restoDoneGra.dto.response.CustomerResponse;
import com.example.restoDoneGra.entity.Customer;

/**
 * Mapper class to convert between Customer entity and DTOs.
 * Handles Entity ↔ DTO conversions.
 */
public class CustomerMapper {

    /**
     * Convert Customer entity to CustomerResponse DTO.
     * Used when sending customer data to client.
     *
     * @param customer Customer entity
     * @return CustomerResponse DTO
     */
    public static CustomerResponse toResponse(Customer customer) {
        if (customer == null) {
            return null;
        }

        return new CustomerResponse(
                customer.getId(),
                customer.getName(),
                customer.getEmail(),
                customer.getPhone(),
                customer.getAddress(),
                customer.getCreatedAt());
    }

    /**
     * Convert CreateCustomerRequest DTO to Customer entity.
     * Used when creating a new customer from client request.
     *
     * @param request CreateCustomerRequest DTO
     * @return Customer entity (not saved yet)
     */
    public static Customer toEntity(CreateCustomerRequest request) {
        if (request == null) {
            return null;
        }

        Customer customer = new Customer();
        customer.setName(request.getName());
        customer.setEmail(request.getEmail());
        customer.setPhone(request.getPhone());
        customer.setAddress(request.getAddress());

        return customer;
    }

    /**
     * Update existing Customer entity with data from request.
     * Used for updating customer details.
     *
     * @param customer Existing customer entity
     * @param request  Update request
     */
    public static void updateEntity(Customer customer, CreateCustomerRequest request) {
        if (customer == null || request == null) {
            return;
        }

        customer.setName(request.getName());
        customer.setEmail(request.getEmail());
        customer.setPhone(request.getPhone());
        customer.setAddress(request.getAddress());
    }
}
