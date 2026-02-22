# Korber-Assignment (Order + Inventory)

## Project Overview

This project implements two Spring Boot microservices that simulate an e-commerce backend system:

* **Inventory Service** → Manages product stock batches with expiry dates
* **Order Service** → Places orders and reserves stock from Inventory Service

The system is designed with:

* Layered Architecture
* Factory Design Pattern
* REST communication
* Liquibase DB migrations
* H2 database
* Swagger API documentation

---

# Tech Stack

* Java 17
* Spring Boot
* Spring Data JPA
* H2 Database
* Liquibase
* OpenAPI / Swagger
* Maven
* Lombok

---

# Project Setup Instructions

## Clone Repository

```
git clone <repo-url>
```

---

## Run Inventory Service

```
cd inventory-service
mvn spring-boot:run
```

Runs on:

```
http://localhost:8081
```

---

## Run Order Service

Open new terminal:

```
cd order-service
mvn spring-boot:run
```

Runs on:

```
http://localhost:8082
```

---

## H2 Database Console

Inventory DB

```
http://localhost:8081/h2-console
```

Order DB

```
http://localhost:8082/h2-console
```

Credentials

```
JDBC URL → jdbc:h2:mem:inventory_db
JDBC URL → jdbc:h2:mem:order_db
User → sa
Password → (empty)
```

---

# API Documentation (Swagger)

Inventory Service

```
http://localhost:8081/swagger-ui.html
```

Order Service

```
http://localhost:8082/swagger-ui.html
```

---

## Inventory APIs

### Get Inventory

```
GET /inventory/{productId}
```

Response

```json
{
  "productId": 1001,
  "productName": "Laptop",
  "batches": [
    {
      "batchId": 1,
      "quantity": 50,
      "expiryDate": "2026-06-25"
    }
  ]
}
```

---

### Reserve Inventory

```
POST /inventory/update
```

Request

```json
{
  "productId": 1001,
  "quantity": 3
}
```

---

---

## Order APIs

### Place Order

```
POST /order
```

Request

```json
{
  "productId": 1002,
  "quantity": 3
}
```

Response

```json
{
  "orderId": 5012,
  "productId": 1002,
  "productName": "Smartphone",
  "quantity": 3,
  "status": "PLACED",
  "reservedFromBatchIds": [3],
  "message": "Order placed. Inventory reserved."
}
```

---

# Testing Instructions

Run all tests:

```
mvn test
```

Tests included:

### Unit Tests

* Service layer logic
* Factory pattern logic
* Reservation algorithm

Frameworks:

* JUnit 5
* Mockito

---

### Integration Tests

Uses:

```
@SpringBootTest
```

Tests:

* REST endpoints
* Database operations
* Service communication

---

#Factory Pattern Usage

Inventory Service uses Factory Pattern to decide inventory handling strategy.

Example:

```
InventoryStrategy strategy = factory.getStrategy(productType);
```

This allows:

* Easy extension for new product types
* Custom reservation logic
* Plug-and-play algorithms

---

# Database Migration

Liquibase runs automatically at application startup.

It:

* Creates tables
* Loads initial CSV data
* Applies schema changes


---

# Design Decisions

* Global exception handling
* Loosely coupled services
* Clean code principles

---

# Author

Prepared as part of Korber Assignment.
