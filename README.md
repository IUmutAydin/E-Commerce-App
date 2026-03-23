# E-Commerce Microservices Application

A microservices-based e-commerce application built with Spring Boot to learn and practice microservices architecture patterns.

## Architecture

This project follows a microservices architecture with the following services:

| Service | Port | Description |
|---------|------|-------------|
| **Discovery Service** | 8761 | Netflix Eureka server for service discovery |
| **Config Server** | 8888 | Centralized configuration management |
| **API Gateway** | 8222 | Single entry point for all microservices |
| **Customer Service** | 8090 | Customer management |
| **Product Service** | 8091 | Product catalog and inventory management |
| **Order Service** | 8092 | Order processing and management |
| **Payment Service** | 8093 | Payment processing |
| **Notification Service** | 8094 | Email notifications |

## Tech Stack

- **Java 21**
- **Spring Boot 3.5.6**
- **Spring Cloud 2025.0.0**
  - Netflix Eureka (Service Discovery)
  - Spring Cloud Config (Centralized Configuration)
  - Spring Cloud Gateway (API Gateway)
  - OpenFeign (Declarative REST Client)
- **Spring Data JPA** (PostgreSQL)
- **Spring Data MongoDB**
- **Apache Kafka** (Event-driven communication)
- **Lombok**
- **Docker**

## Infrastructure

The application uses the following infrastructure components (via Docker Compose):

- **PostgreSQL** - Relational database for services
- **MongoDB** - NoSQL database for notifications
- **Apache Kafka** - Message broker for async communication
- **Zookeeper** - Kafka coordination service
- **MailDev** - Email testing

## Getting Started

### Prerequisites

- Java 21+
- Maven 3.8+
- Docker & Docker Compose

### Run Infrastructure

```bash
docker-compose up -d
```

### Build & Run Services

Start services in the following order:

1. Discovery Service
2. Config Server
3. API Gateway
4. Customer, Product, Order, Payment, Notification Services

```bash
cd services/discovery && mvn spring-boot:run
cd services/config-server && mvn spring-boot:run
cd services/gateway && mvn spring-boot:run
cd services/customer && mvn spring-boot:run
cd services/product && mvn spring-boot:run
cd services/order && mvn spring-boot:run
cd services/payment && mvn spring-boot:run
cd services/notification && mvn spring-boot:run
```

## API Endpoints

All endpoints are accessible through the API Gateway at `http://localhost:8222`

### Customer Service
- `POST /api/v1/customers` - Create customer
- `GET /api/v1/customers/{id}` - Get customer by ID
- `PUT /api/v1/customers/{id}` - Update customer
- `DELETE /api/v1/customers/{id}` - Delete customer

### Product Service
- `POST /api/v1/products` - Create product
- `GET /api/v1/products` - Get all products
- `GET /api/v1/products/{id}` - Get product by ID
- `POST /api/v1/products/purchase` - Purchase products

### Order Service
- `POST /api/v1/orders` - Create order
- `GET /api/v1/orders` - Get all orders
- `GET /api/v1/orders/{id}` - Get order by ID

### Payment Service
- `POST /api/v1/payments` - Process payment

## Event-Driven Communication

The application uses Kafka for asynchronous communication:

- **Order Confirmation** - Published when an order is created
- **Payment Notification** - Published when payment is processed

## Project Structure

```
e-commerce-app/
├── docker-compose.yml
├── services/
│   ├── discovery/          # Eureka Server
│   ├── config-server/      # Config Server
│   ├── gateway/            # API Gateway
│   ├── customer/           # Customer Microservice
│   ├── product/            # Product Microservice
│   ├── order/              # Order Microservice
│   ├── payment/            # Payment Microservice
│   └── notification/       # Notification Microservice
└── README.md
```

## License

This project is open source and available under the [MIT License](LICENSE).
