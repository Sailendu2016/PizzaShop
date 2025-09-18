# 🍕 Pizza Shop Microservices Project

## Overview
This project is a **practice microservices architecture** for a Pizza Shop, built with **Java, Spring Boot, Maven, PostgreSQL, MongoDB, and Docker**.  
It demonstrates **real-world microservice patterns** like service discovery, API gateway, database-per-service, and event-driven communication.

The system is composed of multiple microservices, each handling a specific domain:

- **Product Service** → Manages pizza menu & products (PostgreSQL).
- **Inventory Service** → Manages stock of ingredients (MongoDB).
- **Order Service** → Handles customer orders & order items (PostgreSQL).
- **Payment Service** → Processes payments for orders (PostgreSQL/MySQL).
- **Delivery Service** → Tracks delivery assignments & live status (MongoDB).
- **Customer Service** → Stores customer details & addresses (PostgreSQL).
- (Optional) **Notification Service** → Sends email/SMS notifications (Kafka/RabbitMQ).

---

## Tech Stack
- **Backend Framework:** Spring Boot 3, Spring Data JPA, Spring Web
- **Databases:** PostgreSQL, MongoDB
- **Build Tool:** Maven
- **Containerization:** Docker, Docker Compose
- **Communication:**
  - REST APIs (sync)
  - Kafka (async, event-driven)
- **Tools:** DBeaver (DB client), Postman (API testing)

---

## Architecture
- **Database per Service** → each service has its own database.
- **API Gateway Pattern** → single entry point for clients.
- **Service Discovery** → via Eureka (to be added).
- **Event-driven communication** → via Kafka (Order → Inventory → Delivery).
- **Saga Pattern** (planned) → distributed transaction handling between Order/Payment/Inventory.

---

## Project Structure:
pizza-microservices/
 ├── product-service/       # Spring Boot + Postgres
 ├── order-service/         # Spring Boot + Postgres
 ├── inventory-service/     # Spring Boot + MongoDB
 ├── payment-service/       # Spring Boot + MySQL
 ├── delivery-service/      # Spring Boot + MongoDB
 ├── user-service/          # Spring Boot + Postgres
 ├── api-gateway/           # Spring Cloud Gateway
 ├── service-registry/      # Eureka
 ├── docker-compose.yml     # DBs, Kafka, Services



## Setup & Run

### 1. Start PostgreSQL with Docker
```bash
docker run --name my_postgres_db \
  -e POSTGRES_USER=admin \
  -e POSTGRES_PASSWORD=pgAdmin \
  -e POSTGRES_DB=pos \
  -p 5432:5432 \
  -v pgdata:/var/lib/postgresql/data \
  -d postgres

### 2. Run MongoDB with Docker
docker run --name mongo_db -p 27017:27017 -d mongo

###3. Start product service
cd product-service
mvn spring-boot:run

##########################################################
##  Database Schema

1. Products (Postgres): id, name, description, price

2. Orders (Postgres): id, customer_id, order_date, status

3. Order Items (Postgres): id, order_id, product_id, quantity, price

4. Payments (Postgres/MySQL): id, order_id, amount, status, method

5. Customers (Postgres): id, name, email, phone, address

6. Inventory (MongoDB): { item, quantity, unit }

7. Delivery (MongoDB): { orderId, deliveryPerson, status, location }

###########################################################

# Roadmap

1. Setup Postgres with Docker
2. Create Product Service (Spring Boot + PostgreSQL CRUD)
3. Add Order Service
4. Add Payment Service
5. Add Inventory Service (MongoDB)
6. Add Delivery Service
7. Add Service Registry (Eureka)
8. Add API Gateway
9. Integrate Kafka for events
10. Implement Saga pattern for distributed transactions

##########################################################
