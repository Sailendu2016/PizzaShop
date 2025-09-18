# 🍕 Pizza Shop Microservices Project

## Overview
This project is a **practice microservices architecture** for a Pizza Shop, built with **Java, Spring Boot, Maven, PostgreSQL, MongoDB, MySQL, and Docker**.  
It demonstrates **real-world microservice patterns** like service discovery, API gateway, database-per-service, and event-driven communication.

## Architecture

### Microservices
- **Product Service** (Port: 8081) → Manages pizza menu & products (PostgreSQL)
- **Order Service** (Port: 8082) → Handles customer orders & order items (PostgreSQL)
- **Inventory Service** (Port: 8083) → Manages stock of ingredients (MongoDB)
- **Payment Service** (Port: 8084) → Processes payments for orders (MySQL)
- **Delivery Service** (Port: 8085) → Tracks delivery assignments & live status (MongoDB)
- **User Service** (Port: 8086) → Stores customer details & addresses (PostgreSQL)

### Infrastructure Services
- **API Gateway** (Port: 8080) → Single entry point for clients (Spring Cloud Gateway)
- **Service Registry** (Port: 8761) → Service discovery via Eureka

### Databases
- **PostgreSQL** (Port: 5432) → Product, Order, and User services
- **MongoDB** (Port: 27017) → Inventory and Delivery services
- **MySQL** (Port: 3306) → Payment service

### Message Broker
- **Kafka** (Port: 9092) → Event-driven communication
- **Zookeeper** (Port: 2181) → Kafka coordination

## Tech Stack
- **Backend Framework:** Spring Boot 3, Spring Data JPA, Spring Web
- **Databases:** PostgreSQL, MongoDB, MySQL
- **Build Tool:** Maven
- **Containerization:** Docker, Docker Compose
- **Service Discovery:** Netflix Eureka
- **API Gateway:** Spring Cloud Gateway
- **Communication:**
  - REST APIs (synchronous)
  - Kafka (asynchronous, event-driven)

## Project Structure
```
pizza-microservices/
├── product-service/       # Spring Boot + PostgreSQL
├── order-service/         # Spring Boot + PostgreSQL
├── inventory-service/     # Spring Boot + MongoDB
├── payment-service/       # Spring Boot + MySQL
├── delivery-service/      # Spring Boot + MongoDB
├── user-service/          # Spring Boot + PostgreSQL
├── api-gateway/           # Spring Cloud Gateway
├── service-registry/      # Eureka Server
├── docker-compose.yml     # All services and databases
└── pom.xml               # Parent POM
```

## Quick Start

### Prerequisites
- Java 17+
- Maven 3.6+
- Docker & Docker Compose

### 1. Build All Services
```bash
cd pizza-microservices
mvn clean install
```

### 2. Start Infrastructure (Databases & Message Broker)
```bash
docker-compose up -d postgres mongodb mysql zookeeper kafka
```

### 3. Start Services with Docker Compose
```bash
docker-compose up --build
```

### 4. Access Services
- **API Gateway:** http://localhost:8080
- **Service Registry:** http://localhost:8761
- **Product Service:** http://localhost:8081/api/products
- **Order Service:** http://localhost:8082/api/orders
- **Inventory Service:** http://localhost:8083/api/inventory
- **Payment Service:** http://localhost:8084/api/payments
- **Delivery Service:** http://localhost:8085/api/deliveries
- **User Service:** http://localhost:8086/api/customers

## API Endpoints

### Product Service
- `GET /api/products` - Get all products
- `GET /api/products/{id}` - Get product by ID
- `POST /api/products` - Create new product
- `PUT /api/products/{id}` - Update product
- `DELETE /api/products/{id}` - Delete product

### Order Service
- `GET /api/orders` - Get all orders
- `GET /api/orders/{id}` - Get order by ID
- `POST /api/orders` - Create new order
- `PUT /api/orders/{id}/status` - Update order status

### Inventory Service
- `GET /api/inventory` - Get all inventory items
- `GET /api/inventory/{id}` - Get inventory item by ID
- `POST /api/inventory` - Create new inventory item
- `PUT /api/inventory/{id}/quantity` - Update quantity

### Payment Service
- `GET /api/payments` - Get all payments
- `GET /api/payments/{id}` - Get payment by ID
- `POST /api/payments` - Create new payment
- `POST /api/payments/{id}/process` - Process payment

### Delivery Service
- `GET /api/deliveries` - Get all deliveries
- `GET /api/deliveries/{id}` - Get delivery by ID
- `POST /api/deliveries` - Create new delivery
- `PUT /api/deliveries/{id}/status` - Update delivery status

### User Service
- `GET /api/customers` - Get all customers
- `GET /api/customers/{id}` - Get customer by ID
- `POST /api/customers` - Create new customer
- `PUT /api/customers/{id}` - Update customer

## Database Schemas

### PostgreSQL (Product, Order, User Services)
```sql
-- Products
CREATE TABLE products (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    description TEXT,
    price DECIMAL(10,2) NOT NULL,
    is_available BOOLEAN DEFAULT true
);

-- Orders
CREATE TABLE orders (
    id BIGSERIAL PRIMARY KEY,
    customer_id BIGINT NOT NULL,
    order_date TIMESTAMP,
    status VARCHAR(50) NOT NULL,
    total_amount DECIMAL(10,2)
);

-- Order Items
CREATE TABLE order_items (
    id BIGSERIAL PRIMARY KEY,
    order_id BIGINT REFERENCES orders(id),
    product_id BIGINT NOT NULL,
    quantity INTEGER NOT NULL,
    price DECIMAL(10,2) NOT NULL
);

-- Customers
CREATE TABLE customers (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    phone VARCHAR(20) NOT NULL,
    created_at TIMESTAMP,
    updated_at TIMESTAMP
);

-- Addresses
CREATE TABLE addresses (
    id BIGSERIAL PRIMARY KEY,
    customer_id BIGINT REFERENCES customers(id),
    street_address VARCHAR(255) NOT NULL,
    city VARCHAR(100) NOT NULL,
    state VARCHAR(100) NOT NULL,
    postal_code VARCHAR(20) NOT NULL,
    country VARCHAR(100) NOT NULL,
    is_default BOOLEAN DEFAULT false
);
```

### MySQL (Payment Service)
```sql
-- Payments
CREATE TABLE payments (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    order_id BIGINT NOT NULL,
    amount DECIMAL(10,2) NOT NULL,
    status VARCHAR(50) NOT NULL,
    method VARCHAR(50) NOT NULL,
    transaction_id VARCHAR(255),
    payment_date TIMESTAMP,
    created_at TIMESTAMP
);
```

### MongoDB (Inventory & Delivery Services)
```javascript
// Inventory Collection
{
  "_id": ObjectId,
  "item": String,
  "quantity": Number,
  "unit": String,
  "minStockLevel": Number,
  "isAvailable": Boolean
}

// Delivery Collection
{
  "_id": ObjectId,
  "orderId": Number,
  "deliveryPerson": String,
  "status": String,
  "location": String,
  "assignedAt": Date,
  "pickedUpAt": Date,
  "deliveredAt": Date,
  "notes": String
}
```

## Development

### Running Individual Services
```bash
# Start service registry first
cd service-registry
mvn spring-boot:run

# Then start other services
cd ../product-service
mvn spring-boot:run
```

### Testing
```bash
# Test all services
mvn test

# Test specific service
cd product-service
mvn test
```

## Future Enhancements
1. **Saga Pattern** - Distributed transaction handling
2. **Circuit Breaker** - Fault tolerance with Hystrix/Resilience4j
3. **Distributed Tracing** - Request tracking with Zipkin
4. **Configuration Management** - Centralized config with Spring Cloud Config
5. **Security** - OAuth2/JWT authentication
6. **Monitoring** - Metrics with Micrometer and Prometheus
7. **Notification Service** - Email/SMS notifications via Kafka

## Contributing
1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests
5. Submit a pull request

## License
This project is for educational purposes only.





