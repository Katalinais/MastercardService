# mastercard-service

Microservice that simulates the Mastercard payment provider. Part of the payment gateway system.

## Overview

This service acts as a mock Mastercard payment provider, exposing endpoints that simulate card payment processing. It is designed to be consumed by the payment gateway's core service.

## Tech Stack

- Java 17
- Spring Boot 3.2.5
- Maven

## Port

The service runs on **port 4002**.

## Project Structure

```
src/main/java/com/paymentgateway/mastercard/
├── MastercardServiceApplication.java   # Application entry point
├── controller/
│   └── HealthController.java           # Health check endpoint
└── service/                            # Business logic (to be implemented)
```

## Running the Service

### Prerequisites

- Java 17+
- Maven 3.6+

### Start

```bash
./mvnw spring-boot:run
```

Or build and run the JAR:

```bash
./mvnw clean package
java -jar target/mastercard-service-0.0.1-SNAPSHOT.jar
```

## Endpoints

| Method | Path      | Description              |
|--------|-----------|--------------------------|
| GET    | /health   | Returns service status   |

### Health Check

```
GET http://localhost:4002/health
```

Response:

```json
{
  "service": "mastercard-service",
  "status": "ok"
}
```
