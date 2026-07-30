# Fitness Microservices

A Spring Boot–based fitness microservice project for tracking user activities. The current repository contains the `activity-service`, which validates users, stores activity records, and publishes activity events for downstream processing.

![Java](https://img.shields.io/badge/Java-24-blue)
![Spring%20Boot](https://img.shields.io/badge/Spring%20Boot-3.5.5-6DB33F)

## Architecture Overview

This repository currently contains one deployable service (`activity-service`) integrated into a broader ecosystem using Spring Cloud Config, Eureka service discovery, MongoDB, and RabbitMQ.

```mermaid
flowchart LR
    Client["Client"] --> Gateway["API Gateway<br>TODO: external service"]
    Gateway --> Activity["activity-service"]
    Activity --> Mongo[("MongoDB")]
    Activity --> Rabbit[("RabbitMQ")]
    Activity --> UserService["USER-SERVICE<br>/api/users/:userId/validate"]
    Activity --> Eureka["Eureka Server"]
    Activity --> Config["Config Server"]
```

## Tech Stack

- **Language / Framework**
  - Java 24
  - Spring Boot 3.5.5
  - Spring Web
  - Spring WebFlux (`WebClient`)
  - Spring Cloud 2025.0.0
- **Database**
  - MongoDB (`spring-boot-starter-data-mongodb`)
- **Messaging**
  - RabbitMQ (`spring-boot-starter-amqp`)
- **Service Discovery**
  - Eureka Client (`spring-cloud-starter-netflix-eureka-client`)
- **Build Tool**
  - Maven (with Maven Wrapper)
- **Containerization**
  - Not present in this repository (no Dockerfile / docker-compose file found)

## Microservices

| Service | Port | Responsibility |
|---|---|---|
| `activity-service` | Not explicitly set in in-repo config (`application.yml`); defaults to `8080` unless provided externally | Exposes activity APIs, validates users via `USER-SERVICE`, persists activity documents in MongoDB, and publishes events to RabbitMQ. |

## Prerequisites

- Java 24
- Maven 3.9+ (or use `./mvnw`)
- MongoDB
- RabbitMQ
- Spring Cloud Config Server (expected at `http://localhost:8888` by default)
- Eureka Server
- USER-SERVICE available in discovery as `USER-SERVICE`

## Getting Started

### 1) Clone the repository

```bash
git clone https://github.com/Mithun-veerabuthiran/Fitness_Microservices.git
cd Fitness_Microservices
```

### 2) Build

```bash
./mvnw clean install
```

### 3) Start services in order

1. Config Server
2. Eureka Server
3. MongoDB
4. RabbitMQ
5. USER-SERVICE
6. `activity-service`

### 4) Run `activity-service`

```bash
./mvnw spring-boot:run
```

## Configuration

In-repo configuration (`/src/main/resources/application.yml`):

```yaml
spring:
  application:
    name: activity-service
  config:
    import: optional:configserver:http://localhost:8888
```

Required external configuration keys referenced by code:

- `app.rabbitmq.queue.name`
- `app.rabbitmq.exchange.name`
- `app.rabbitmq.routing.key`
- `spring.data.mongodb.*`
- `spring.rabbitmq.*`
- `eureka.client.*`

Notes:
- No `application-*.yml` profiles found in this repository.
- No `.env.example` file found in this repository.

## API Documentation

Swagger/OpenAPI configuration was not found in this repository.

Discovered endpoints in `activity-service`:

- `POST /api/activities` (header: `X-User-ID`)
- `GET /api/activities` (header: `X-User-ID`)
- `GET /api/activities/{activityId}`

## Project Structure

```text
Fitness_Microservices/
├── .mvn/
├── mvnw
├── mvnw.cmd
├── pom.xml
└── src/
    ├── main/
    │   ├── java/com/fitness/activityservice/
    │   │   ├── ActivityserviceApplication.java
    │   │   ├── Controller/
    │   │   ├── Repository/
    │   │   ├── Service/
    │   │   ├── config/
    │   │   ├── dto/
    │   │   └── model/
    │   └── resources/
    │       └── application.yml
    └── test/
        └── java/com/fitness/activityservice/
            └── ActivityserviceApplicationTests.java
```

## Contributing

1. Fork the repository.
2. Create a feature branch.
3. Commit focused changes with clear messages.
4. Open a pull request against `main`.
