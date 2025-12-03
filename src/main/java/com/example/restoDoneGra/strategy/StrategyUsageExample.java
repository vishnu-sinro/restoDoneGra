package com.example.restoDoneGra.strategy;

import com.example.restoDoneGra.entity.Order;
import com.example.restoDoneGra.entity.OrderItem;
import com.example.restoDoneGra.strategy.delivery.*;
import com.example.restoDoneGra.strategy.discount.*;
import com.example.restoDoneGra.strategy.payment.*;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * Comprehensive example demonstrating all three Strategy Pattern
 * implementations:
 * 1. Payment Strategy
 * 2. Delivery Strategy
 * 3. Discount Strategy
 */
@Component
public class StrategyUsageExample {

    /**
     * Example 1: Payment Strategies
     */
    public void demonstratePaymentStrategies() {
        double amount = 500.0;

        System.out.println("\n=== PAYMENT STRATEGIES DEMO ===\n");

        // Strategy 1: Cash Payment
        PaymentStrategy cashPayment = new CashPayment();
        cashPayment.processPayment(amount);

        System.out.println();

        // Strategy 2: Card Payment
        PaymentStrategy cardPayment = new CardPayment(
                "1234567890123456",
                "John Doe",
                "123",
                "12/25");
        cardPayment.processPayment(amount);

        System.out.println();

        // Strategy 3: UPI Payment
        PaymentStrategy upiPayment = new UpiPayment("john@upi");
        upiPayment.processPayment(amount);

        System.out.println();

        // Strategy 4: Wallet Payment
        PaymentStrategy walletPayment = new WalletPayment("WALLET123");
        walletPayment.processPayment(amount);
    }

    /**
     * Example 2: Delivery Strategies
     */
    public void demonstrateDeliveryStrategies() {
        System.out.println("\n=== DELIVERY STRATEGIES DEMO ===\n");

        // Strategy 1: Home Delivery
        DeliveryStrategy homeDelivery = new HomeDelivery("123 Main Street", 5.0);
        double charge1 = homeDelivery.calculateDeliveryCharge();
        System.out.println("Charge: ₹" + charge1);

        System.out.println();

        // Strategy 2: Dine-In
        DeliveryStrategy dineIn = new DineInDelivery("T-15");
        double charge2 = dineIn.calculateDeliveryCharge();
        System.out.println("Charge: ₹" + charge2);

        System.out.println();

        // Strategy 3: Takeaway
        DeliveryStrategy takeaway = new TakeawayDelivery("6:00 PM");
        double charge3 = takeaway.calculateDeliveryCharge();
        System.out.println("Charge: ₹" + charge3);
    }

    /**
     * Example 3: Discount Strategies
     */
    public void demonstrateDiscountStrategies() {
        double subtotal = 1000.0;
        List<OrderItem> items = new ArrayList<>(); // Empty for demo

        System.out.println("\n=== DISCOUNT STRATEGIES DEMO ===\n");

        // Strategy 1: Percentage Discount
        DiscountStrategy percentageDiscount = new PercentageDiscount(10); // 10% off
        double discount1 = percentageDiscount.calculateDiscount(subtotal, items);
        System.out.println("Final: ₹" + (subtotal - discount1));

        System.out.println();

        // Strategy 2: Fixed Amount Discount
        DiscountStrategy fixedDiscount = new FixedAmountDiscount(100); // ₹100 off
        double discount2 = fixedDiscount.calculateDiscount(subtotal, items);
        System.out.println("Final: ₹" + (subtotal - discount2));

        System.out.println();

        // Strategy 3: No Discount
        DiscountStrategy noDiscount = new NoDiscount();
        double discount3 = noDiscount.calculateDiscount(subtotal, items);
        System.out.println("Final: ₹" + (subtotal - discount3));
    }

    /**
     * Example 4: Complete Order Flow with All Strategies
     */
    public void demonstrateCompleteOrderFlow() {
        System.out.println("\n=== COMPLETE ORDER FLOW ===\n");

        // Order details
        double subtotal = 800.0;
        List<OrderItem> items = new ArrayList<>();

        System.out.println("Order Subtotal: ₹" + subtotal);
        System.out.println();

        // Step 1: Apply Discount Strategy
        DiscountStrategy discountStrategy = new PercentageDiscount(15); // 15% off
        double discountAmount = discountStrategy.calculateDiscount(subtotal, items);
        double afterDiscount = subtotal - discountAmount;

        System.out.println();

        // Step 2: Calculate Delivery Charge
        DeliveryStrategy deliveryStrategy = new HomeDelivery("456 Oak Avenue", 3.5);
        double deliveryCharge = deliveryStrategy.calculateDeliveryCharge();

        System.out.println();

        // Step 3: Calculate Tax (5%)
        double tax = afterDiscount * 0.05;
        System.out.println("Tax (5%): ₹" + tax);

        // Step 4: Calculate Total
        double total = afterDiscount + deliveryCharge + tax;
        System.out.println("\n--- ORDER SUMMARY ---");
        System.out.println("Subtotal: ₹" + subtotal);
        System.out.println("Discount: -₹" + discountAmount);
        System.out.println("After Discount: ₹" + afterDiscount);
        System.out.println("Delivery: +₹" + deliveryCharge);
        System.out.println("Tax: +₹" + tax);
        System.out.println("TOTAL: ₹" + total);
        System.out.println("---------------------");

        System.out.println();

        // Step 5: Process Payment
        PaymentStrategy paymentStrategy = new CardPayment(
                "4532123456789012",
                "Jane Smith",
                "456",
                "06/26");
        boolean paymentSuccess = paymentStrategy.processPayment(total);

        if (paymentSuccess) {
            System.out.println("\n✅ Order completed successfully!");
        } else {
            System.out.println("\n❌ Payment failed!");
        }
    }

    /**
     * Example 5: Runtime Strategy Selection
     */
    public void demonstrateRuntimeSelection(String paymentMethod, String deliveryType, String discountType) {
        System.out.println("\n=== RUNTIME STRATEGY SELECTION ===\n");

        double subtotal = 600.0;

        // Select payment strategy at runtime
        PaymentStrategy paymentStrategy;
        switch (paymentMethod) {
            case "CASH":
                paymentStrategy = new CashPayment();
                break;
            case "CARD":
                paymentStrategy = new CardPayment("1234567890123456", "User", "123", "12/25");
                break;
            case "UPI":
                paymentStrategy = new UpiPayment("user@upi");
                break;
            case "WALLET":
                paymentStrategy = new WalletPayment("WALLET456");
                break;
            default:
                paymentStrategy = new CashPayment();
        }

        // Select delivery strategy at runtime
        DeliveryStrategy deliveryStrategy;
        switch (deliveryType) {
            case "HOME":
                deliveryStrategy = new HomeDelivery("789 Pine Road", 4.0);
                break;
            case "DINE_IN":
                deliveryStrategy = new DineInDelivery("T-20");
                break;
            case "TAKEAWAY":
                deliveryStrategy = new TakeawayDelivery("7:00 PM");
                break;
            default:
                deliveryStrategy = new TakeawayDelivery("ASAP");
        }

        // Select discount strategy at runtime
        DiscountStrategy discountStrategy;
        switch (discountType) {
            case "PERCENTAGE":
                discountStrategy = new PercentageDiscount(20);
                break;
            case "FIXED":
                discountStrategy = new FixedAmountDiscount(150);
                break;
            case "NONE":
            default:
                discountStrategy = new NoDiscount();
        }

        // Process order with selected strategies
        System.out.println("Selected Payment: " + paymentStrategy.getPaymentMethod());
        System.out.println("Selected Delivery: " + deliveryStrategy.getDeliveryType());
        System.out.println("Selected Discount: " + discountStrategy.getDiscountType());
        System.out.println();

        double discount = discountStrategy.calculateDiscount(subtotal, new ArrayList<>());
        double delivery = deliveryStrategy.calculateDeliveryCharge();
        double total = subtotal - discount + delivery;

        System.out.println("\nTotal: ₹" + total);
        paymentStrategy.processPayment(total);
    }
}
