# Order Service Microservice

A Spring Boot microservice for managing orders, built with a layered architecture (Controller, Service, Repository, Entity) and connected to a PostgreSQL database via JPA/Hibernate.

## Overview

This project simulates a single extracted service in a Strangler Fig migration pattern, where individual features are gradually moved out of a legacy monolith into independent Java microservices.

## Tech Stack

- Java 17
- Spring Boot 3.5
- Spring Data JPA / Hibernate
- PostgreSQL
- Lombok
- Maven

## Features

- Full CRUD REST API for order management
- Layered architecture: Controller → Service → Repository → Entity
- Global exception handling via `@RestControllerAdvice`
- Custom `OrderNotFoundException` with proper HTTP status codes
- PostgreSQL persistence with auto-generated schema via Hibernate
- Auto-timestamping with `@PrePersist`

## API Endpoints

| Method | Endpoint              | Description           |
|--------|-----------------------|------------------------|
| GET    | `/api/orders`         | Get all orders         |
| GET    | `/api/orders/{id}`    | Get order by ID        |
| POST   | `/api/orders`         | Create a new order      |
| PUT    | `/api/orders/{id}`    | Update an existing order |
| DELETE | `/api/orders/{id}`    | Delete an order         |

## Entity Structure

```java
Order {
    Long id
    Long customerId
    Long productId
    Integer quantity
    String status      // PENDING, CONFIRMED, CANCELLED
    LocalDateTime createdAt
}
```

## Running Locally

1. Clone the repository
```bash
git clone https://github.com/yourusername/order-service-microservice.git
```

2. Create a PostgreSQL database named `orderdb`

3. Update `src/main/resources/application.properties` with your database credentials

4. Run the application
```bash
./mvnw spring-boot:run
```

The service runs on port `8082`.

## Database Schema

The `orders` table is automatically created by Hibernate on application startup (`spring.jpa.hibernate.ddl-auto=update`).

A reference schema is available at `src/main/resources/schema-reference.sql` for manual setup or documentation purposes.

```sql
CREATE TABLE orders (
    id BIGSERIAL PRIMARY KEY,
    customer_id BIGINT NOT NULL,
    product_id BIGINT NOT NULL,
    quantity INTEGER NOT NULL,
    status VARCHAR(255) NOT NULL,
    created_at TIMESTAMP
);
```

## Example Request

```bash
POST /api/orders
Content-Type: application/json

{
    "customerId": 1,
    "productId": 2,
    "quantity": 3,
    "status": "PENDING"
}
```

## Architecture Notes

This service follows the standard Spring Boot layered architecture:

- **Entity** (`Order.java`) — maps to the `orders` table via JPA
- **Repository** (`OrderRepository.java`) — extends `JpaRepository` for auto-generated CRUD operations
- **Service** (`OrderService.java`) — contains business logic and validation
- **Controller** (`OrderController.java`) — exposes REST endpoints, handles HTTP request/response binding

## License

This project is licensed under the MIT License.