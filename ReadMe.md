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
