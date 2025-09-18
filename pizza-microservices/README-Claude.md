# Pizza Microservices Architecture - Complete Project Guide

## 🏗️ Architecture Overview

```
┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│   React Web UI │    │  Mobile App     │    │   Admin Panel   │
└─────────┬───────┘    └─────────┬───────┘    └─────────┬───────┘
          │                      │                      │
          └──────────────────────┼──────────────────────┘
                                 │
                    ┌─────────────────┐
                    │  API Gateway    │
                    │  (Port: 8080)   │
                    └─────────┬───────┘
                              │
          ┌───────────────────┼───────────────────┐
          │                   │                   │
┌─────────▼───────┐  ┌────────▼────────┐  ┌──────▼──────┐
│ Product Service │  │  Order Service  │  │User Service │
│   (Port: 8081)  │  │   (Port: 8082)  │  │(Port: 8083) │
│   PostgreSQL    │  │    MongoDB      │  │ PostgreSQL  │
└─────────────────┘  └─────────────────┘  └─────────────┘
          │                   │                   │
┌─────────▼───────┐  ┌────────▼────────┐  ┌──────▼──────┐
│Inventory Service│  │ Payment Service │  │Notification │
│   (Port: 8084)  │  │   (Port: 8085)  │  │  Service    │
│     Redis       │  │   PostgreSQL    │  │(Port: 8086) │
└─────────────────┘  └─────────────────┘  └─────────────┘
          │                   │                   │
┌─────────▼───────┐  ┌────────▼────────┐  ┌──────▼──────┐
│Delivery Service │  │ Analytics Svc   │  │Config Server│
│   (Port: 8087)  │  │   (Port: 8088)  │  │(Port: 8071) │
│    MongoDB      │  │   Elasticsearch │  │             │
└─────────────────┘  └─────────────────┘  └─────────────┘
          │
┌─────────▼───────┐
│ Discovery Svc   │
│  (Port: 8761)   │
└─────────────────┘
```

## 📋 Services Overview

| Service | Port | Database | Primary Responsibility |
|---------|------|----------|------------------------|
| **Config Server** | 8071 | - | Centralized configuration management |
| **Discovery Service** | 8761 | - | Service registration & discovery (Eureka) |
| **API Gateway** | 8080 | - | Single entry point, routing, authentication |
| **Product Service** | 8081 | PostgreSQL | Pizza catalog, menu management |
| **Order Service** | 8082 | MongoDB | Order processing, order lifecycle |
| **User Service** | 8083 | PostgreSQL | User management, authentication |
| **Inventory Service** | 8084 | Redis | Real-time inventory tracking |
| **Payment Service** | 8085 | PostgreSQL | Payment processing |
| **Notification Service** | 8086 | - | Email/SMS notifications |
| **Delivery Service** | 8087 | MongoDB | Delivery tracking, rider management |
| **Analytics Service** | 8088 | Elasticsearch | Business intelligence, reporting |

## 🎯 Design Patterns Implemented

### 1. **Saga Pattern** (Order Service)
- Choreography-based saga for order processing
- Handles distributed transactions across services

### 2. **CQRS Pattern** (Analytics Service)
- Separate read/write models
- Event sourcing for audit trails

### 3. **Circuit Breaker** (All services)
- Hystrix/Resilience4j implementation
- Prevents cascade failures

### 4. **API Gateway Pattern**
- Single entry point
- Authentication, rate limiting, routing

### 5. **Database per Service**
- Each service owns its data
- Different databases for different needs

### 6. **Event-Driven Architecture**
- Apache Kafka for inter-service communication
- Async processing

## 🚀 Quick Start Guide

### Prerequisites
- Java 17+
- Docker & Docker Compose
- Maven 3.8+
- Node.js 16+ (for React frontend)

### 1. Clone and Setup
```bash
git clone <your-repo>
cd pizza-microservices
```

### 2. Start Infrastructure Services
```bash
# Start databases and messaging
docker-compose -f docker-compose-infra.yml up -d
```

### 3. Start Core Services (in order)
```bash
# 1. Config Server
cd config-server && mvn spring-boot:run &

# 2. Discovery Service
cd discovery-service && mvn spring-boot:run &

# 3. API Gateway
cd api-gateway && mvn spring-boot:run &

# 4. Business Services
cd user-service && mvn spring-boot:run &
cd product-service && mvn spring-boot:run &
cd inventory-service && mvn spring-boot:run &
cd order-service && mvn spring-boot:run &
cd payment-service && mvn spring-boot:run &
cd delivery-service && mvn spring-boot:run &
cd notification-service && mvn spring-boot:run &
cd analytics-service && mvn spring-boot:run &
```

### 4. Start Frontend
```bash
cd pizza-web-ui && npm start
```

## 📁 Project Structure

```
pizza-microservices/
├── config-server/
├── discovery-service/
├── api-gateway/
├── user-service/
├── product-service/
├── inventory-service/
├── order-service/
├── payment-service/
├── notification-service/
├── delivery-service/
├── analytics-service/
├── pizza-web-ui/
├── docker-compose-infra.yml
├── docker-compose.yml
├── README.md
└── docs/
```

## 🔧 Technology Stack

### Backend
- **Java 17** with Spring Boot 3.x
- **Spring Cloud 2023.x** (Gateway, Config, Discovery)
- **Spring Security** with JWT
- **Spring Data JPA** & **Spring Data MongoDB**
- **Redis** for caching
- **Apache Kafka** for messaging
- **Elasticsearch** for analytics
- **Docker** for containerization

### Frontend
- **React 18** with TypeScript
- **Material-UI** for components
- **Redux Toolkit** for state management
- **React Query** for API calls

### Databases
- **PostgreSQL** - User, Product, Payment services
- **MongoDB** - Order, Delivery services
- **Redis** - Inventory service, caching
- **Elasticsearch** - Analytics service

## 🏃‍♂️ Minimum Resource Requirements

### Development Environment
- **RAM**: 8GB minimum, 16GB recommended
- **CPU**: 4 cores minimum
- **Storage**: 10GB free space
- **Java Heap**: Set `-Xmx512m` per service

### Docker Resource Limits
```yaml
# In docker-compose.yml
services:
  service-name:
    deploy:
      resources:
        limits:
          memory: 512M
        reservations:
          memory: 256M
```

## 📊 Service Startup Order & Dependencies

1. **Infrastructure Services** (Docker Compose)
   - PostgreSQL, MongoDB, Redis, Kafka, Elasticsearch

2. **Core Services** (Sequential)
   - Config Server (8071) - No dependencies
   - Discovery Service (8761) - Depends on Config Server
   - API Gateway (8080) - Depends on Discovery Service

3. **Business Services** (Parallel after core services)
   - User Service (8083)
   - Product Service (8081)
   - Inventory Service (8084)
   - Payment Service (8085)
   - Notification Service (8086)

4. **Dependent Services**
   - Order Service (8082) - Depends on User, Product, Inventory
   - Delivery Service (8087) - Depends on Order Service
   - Analytics Service (8088) - Consumes events from all services

## 🎛️ Key Configuration Files

### application-dev.yml (Per Service)
```yaml
server:
  port: ${PORT:8081}

spring:
  application:
    name: product-service
  profiles:
    active: dev
  config:
    import: "configserver:http://localhost:8071"
  cloud:
    config:
      fail-fast: true
      retry:
        initial-interval: 3000

eureka:
  client:
    service-url:
      defaultZone: http://localhost:8761/eureka/
    fetch-registry: true
    register-with-eureka: true

management:
  endpoints:
    web:
      exposure:
        include: health,info,metrics
  endpoint:
    health:
      show-details: always
```

## 🧪 Testing Strategy

### Unit Tests
- JUnit 5 + Mockito
- TestContainers for integration tests
- WireMock for external service mocking

### API Testing
- Postman collections provided
- Contract testing with Pact

### Load Testing
- JMeter scripts for performance testing
- K6 for modern load testing

## 📈 Monitoring & Observability

### Logging
- **Logback** with structured logging
- **ELK Stack** (Elasticsearch, Logstash, Kibana)
- Centralized log aggregation

### Metrics
- **Micrometer** with Prometheus
- **Grafana** dashboards
- Custom business metrics

### Tracing
- **Spring Cloud Sleuth** with Zipkin
- Distributed tracing across services

## 🔐 Security Implementation

### Authentication & Authorization
- **JWT** tokens with Spring Security
- **OAuth 2.0** with Keycloak integration
- Role-based access control (RBAC)

### API Security
- Rate limiting in API Gateway
- CORS configuration
- Input validation and sanitization

## 📚 Interview Preparation Topics

### Microservices Concepts
1. Service decomposition strategies
2. Data consistency patterns (Saga, 2PC)
3. Communication patterns (Sync vs Async)
4. Service mesh concepts
5. Distributed caching strategies

### Technical Challenges
1. Handling partial failures
2. Service discovery mechanisms
3. Configuration management
4. Database per service pattern
5. Event sourcing and CQRS

### Spring Boot/Cloud Features
1. Auto-configuration principles
2. Actuator endpoints
3. Circuit breaker implementation
4. Load balancing strategies
5. Gateway filters and predicates

## 🎯 Key Features Demonstrated

### Business Logic
- **Pizza Customization**: Size, toppings, crust types
- **Dynamic Pricing**: Based on toppings and size
- **Real-time Inventory**: Check ingredient availability
- **Order Tracking**: Real-time status updates
- **Delivery Management**: Rider assignment and tracking
- **Payment Integration**: Multiple payment methods
- **Loyalty Program**: Points and rewards system

### Technical Features
- **Service Discovery**: Automatic service registration
- **Load Balancing**: Client-side load balancing
- **Circuit Breaker**: Fault tolerance mechanisms
- **Distributed Tracing**: Request tracing across services
- **Event Sourcing**: Audit trail for orders
- **CQRS**: Separate read/write models
- **Caching**: Multi-level caching strategy

## 📝 Sample API Endpoints

### Product Service
- `GET /api/products` - Get all pizzas
- `GET /api/products/{id}` - Get specific pizza
- `POST /api/products` - Create new pizza (admin)
- `PUT /api/products/{id}` - Update pizza (admin)

### Order Service  
- `POST /api/orders` - Place new order
- `GET /api/orders/{id}` - Get order details
- `PUT /api/orders/{id}/status` - Update order status
- `GET /api/orders/user/{userId}` - Get user orders

### Payment Service
- `POST /api/payments` - Process payment
- `GET /api/payments/{id}` - Get payment status
- `POST /api/payments/{id}/refund` - Process refund

## 🚀 Deployment Options

### Local Development
- Individual service startup
- Docker Compose for dependencies

### Container Deployment
- Full Docker Compose deployment
- Kubernetes manifests provided
- Helm charts for production

### Cloud Deployment
- AWS ECS/EKS ready
- Azure Container Instances
- Google Cloud Run compatible

---

## Next Steps

1. **Start with Config Server** - Get familiar with externalized configuration
2. **Implement User Service** - Authentication and user management
3. **Build Product Service** - Core business entity
4. **Add Order Service** - Complex business logic with saga pattern
5. **Integrate Payment** - External service integration
6. **Implement Frontend** - React integration
7. **Add Monitoring** - Observability stack
8. **Performance Testing** - Load testing and optimization

This project covers all major microservices patterns and will give you comprehensive talking points for your interviews. Each service can be discussed in detail, from architectural decisions to implementation challenges.
