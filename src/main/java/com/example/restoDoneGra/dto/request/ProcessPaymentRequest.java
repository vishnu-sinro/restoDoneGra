package com.example.restoDoneGra.dto.request;

import com.example.restoDoneGra.entity.enums.PaymentMethod;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Request DTO for processing payment.
 * Contains payment method and any required payment details.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProcessPaymentRequest {

    @NotNull(message = "Payment method is required")
    private PaymentMethod paymentMethod;

    // Payment-specific details (can be expanded based on payment strategy)
    private String cardNumber; // For CARD payment
    private String upiId; // For UPI payment
    private String walletId; // For WALLET payment
}
