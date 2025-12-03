# 🍽️ RestoDoneGra - Restaurant Order Management System

A comprehensive Spring Boot application demonstrating **SOLID principles** and **Design Patterns** (Singleton, Factory, Strategy) in a real-world restaurant order management scenario.

## 📋 Table of Contents
- [Overview](#overview)
- [Features](#features)
- [Tech Stack](#tech-stack)
- [Design Patterns](#design-patterns)
- [Project Structure](#project-structure)
- [Getting Started](#getting-started)
- [API Endpoints](#api-endpoints)
- [Database Schema](#database-schema)
- [Contributing](#contributing)

## 🎯 Overview

RestoDoneGra is a full-featured restaurant order management system built with Spring Boot. The project serves as a practical demonstration of:
- Clean architecture principles
- SOLID design principles
- Gang of Four (GoF) design patterns
- Spring Boot best practices
- JPA/Hibernate relationships
- RESTful API design

## ✨ Features

### Core Functionality
- 👤 **Customer Management** - Registration, profile management
- 🍕 **Menu Management** - CRUD operations for menu items with categories
- 📦 **Order Processing** - Complete order lifecycle management
- 💳 **Payment Processing** - Multiple payment methods (Cash, Card, UPI, Wallet)
- 🚗 **Delivery Management** - Dine-in, Takeaway, Home Delivery
- 💰 **Discount System** - Percentage and fixed amount discounts
- 📧 **Notifications** - Email, SMS, and Push notifications
- 📊 **Audit Logging** - Comprehensive activity tracking

### Design Patterns Implemented

#### 1️⃣ Singleton Pattern
- **ConfigurationManager** - Single source of truth for app configuration
- **AuditLogger** - Centralized audit logging

#### 2️⃣ Factory Pattern
- **NotificationFactory** - Creates Email, SMS, and Push notifications

#### 3️⃣ Strategy Pattern
- **PaymentStrategy** - Cash, Card, UPI, Wallet payment processing
- **DeliveryStrategy** - Dine-in, Takeaway, Home Delivery handling
- **DiscountStrategy** - Percentage, Fixed Amount, No Discount calculations

## 🛠️ Tech Stack

- **Java 17**
- **Spring Boot 4.0.0**
  - Spring Data JPA
  - Spring Web MVC
- **PostgreSQL** - Database
- **Lombok** - Boilerplate reduction
- **SLF4J** - Logging
- **Maven** - Build tool

## 🏗️ Project Structure

```
restoDoneGra/
├── src/main/java/com/example/restoDoneGra/
│   ├── entity/              # JPA Entities
│   │   ├── Customer.java
│   │   ├── MenuItem.java
│   │   ├── Order.java
│   │   ├── OrderItem.java
│   │   └── enums/           # Enumerations
│   │       ├── MenuCategory.java
│   │       ├── OrderStatus.java
│   │       ├── PaymentMethod.java
│   │       └── DeliveryType.java
│   │
│   ├── repository/          # Spring Data JPA Repositories
│   │   ├── CustomerRepository.java
│   │   ├── MenuItemRepository.java
│   │   ├── OrderRepository.java
│   │   └── OrderItemRepository.java
│   │
│   ├── dto/                 # Data Transfer Objects
│   │   ├── request/         # Request DTOs
│   │   ├── response/        # Response DTOs
│   │   └── mapper/          # Entity-DTO Mappers
│   │
│   ├── singleton/           # Singleton Pattern
│   │   ├── ConfigurationManager.java
│   │   └── AuditLogger.java
│   │
│   ├── factory/             # Factory Pattern
│   │   ├── NotificationFactory.java
│   │   └── notification/    # Notification implementations
│   │       ├── Notification.java
│   │       ├── EmailNotification.java
│   │       ├── SmsNotification.java
│   │       └── PushNotification.java
│   │
│   └── strategy/            # Strategy Pattern
│       ├── payment/         # Payment strategies
│       │   ├── PaymentStrategy.java
│       │   ├── CashPayment.java
│       │   ├── CardPayment.java
│       │   ├── UpiPayment.java
│       │   └── WalletPayment.java
│       ├── delivery/        # Delivery strategies
│       │   ├── DeliveryStrategy.java
│       │   ├── HomeDelivery.java
│       │   ├── DineInDelivery.java
│       │   └── TakeawayDelivery.java
│       └── discount/        # Discount strategies
│           ├── DiscountStrategy.java
│           ├── PercentageDiscount.java
│           ├── FixedAmountDiscount.java
│           └── NoDiscount.java
```

## 🚀 Getting Started

### Prerequisites
- Java 17 or higher
- Maven 3.6+
- PostgreSQL 12+

### Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/YOUR_USERNAME/restoDoneGra.git
   cd restoDoneGra
   ```

2. **Configure Database**
   
   Update `src/main/resources/application.properties`:
   ```properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/restodone
   spring.datasource.username=your_username
   spring.datasource.password=your_password
   ```

3. **Build the project**
   ```bash
   mvn clean install
   ```

4. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

The application will start on `http://localhost:8080`

## 📡 API Endpoints

### Customer Management
- `POST /api/customers` - Register new customer
- `GET /api/customers/{id}` - Get customer details
- `GET /api/customers` - List all customers

### Menu Management
- `POST /api/menu-items` - Add menu item
- `GET /api/menu-items` - List all menu items
- `GET /api/menu-items/category/{category}` - Get items by category
- `PUT /api/menu-items/{id}` - Update menu item

### Order Management
- `POST /api/orders` - Create new order
- `GET /api/orders/{id}` - Get order details
- `GET /api/orders/customer/{customerId}` - Get customer orders
- `PUT /api/orders/{id}/status` - Update order status

## 🗄️ Database Schema

### Key Entities

**Customer**
- id (UUID, PK)
- name, email, phone, address
- One-to-Many → Orders

**MenuItem**
- id (UUID, PK)
- name, description, price
- category (enum), available (boolean)

**Order**
- id (UUID, PK)
- customer_id (FK)
- subtotal, discount, tax, delivery_charge, total
- order_status, payment_method, delivery_type
- Many-to-One → Customer
- One-to-Many → OrderItems

**OrderItem**
- id (UUID, PK)
- order_id (FK), menu_item_id (FK)
- quantity, price_at_order, subtotal
- Many-to-One → Order
- Many-to-One → MenuItem

## 🎓 Learning Objectives

This project demonstrates:

### SOLID Principles
- **S**ingle Responsibility - Each class has one job
- **O**pen/Closed - Open for extension, closed for modification
- **L**iskov Substitution - Subtypes are substitutable
- **I**nterface Segregation - Specific interfaces
- **D**ependency Inversion - Depend on abstractions

### Design Patterns
- **Singleton** - One instance (ConfigurationManager, AuditLogger)
- **Factory** - Object creation (NotificationFactory)
- **Strategy** - Interchangeable algorithms (Payment, Delivery, Discount)

### Spring Boot Concepts
- Dependency Injection
- Spring Data JPA
- Repository Pattern
- DTO Pattern
- RESTful API Design

## 🤝 Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

1. Fork the project
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📝 License

This project is created for educational purposes.

## 👨‍💻 Author

**Vishnu**

## 🙏 Acknowledgments

- Spring Boot Documentation
- Gang of Four Design Patterns
- Clean Code principles by Robert C. Martin

---

⭐ **Star this repo if you found it helpful!**
