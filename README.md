# Train Ticketing System – README

## Overview

This project represents a backend application for a Train Ticketing System implemented using a Microservices Architecture with Spring Boot and Java 17.

The implementation was designed around clean architecture principles, scalability, maintainability, and separation of concerns.

The system supports:
- Train management
- Route and schedule management
- Ticket booking
- Overbooking prevention
- Route searching
- Delay notifications
- Email notifications
- Dynamic pricing
- JWT Authentication & Authorization

---

# Architecture Choice

## Why Microservices Architecture?

Instead of implementing a monolithic application, the system was designed using a Microservices Architecture.

### Motivation

A train ticketing platform naturally contains multiple independent business domains:
- authentication
- bookings
- train management
- notifications
- pricing

Separating these concerns into dedicated services provides:
- better scalability
- easier maintenance
- cleaner code organization
- lower coupling
- easier testing
- independent deployment possibilities

Each microservice owns:
- its own business logic
- its own database
- its own responsibilities

This follows modern backend engineering practices used in real-world distributed systems.

---

# Implemented Microservices

## 1. API Gateway

Acts as a single entry point for all client requests.

### Responsibilities
- request routing
- centralized API access
- CORS configuration
- service exposure

### Why?
Using an API Gateway reduces direct coupling between clients and services while providing centralized routing.

---

## 2. Auth Service

Responsible for authentication and authorization.

### Responsibilities
- user registration
- login
- JWT token generation
- password encryption
- role management

### Technologies
- Spring Security
- JWT
- BCrypt

### Why?
Authentication is isolated into its own service because security concerns should remain independent from business logic.

This follows:
- Single Responsibility Principle
- Separation of Concerns

---

## 3. Ticket Service

Core business service responsible for train management and route searching.

### Responsibilities
- add/update/delete trains
- add/update/delete stations
- manage train routes
- manage schedules
- search direct routes
- search routes with one train change
- delay management

### Why?
This service encapsulates all train-related domain logic.

The route searching algorithm was intentionally separated into dedicated methods to improve readability and maintainability.

---

## 4. Booking Service

Responsible for train reservations.

### Responsibilities
- create bookings
- validate seat availability
- prevent overbooking
- retrieve bookings by train

### Why?
Booking logic is business-critical and must remain isolated from train management.

This also allowed implementing:
- seat validation
- booking consistency
- notification integration

---

## 5. Notification Service

Handles all notifications and communication.

### Responsibilities
- booking confirmation notifications
- delay notifications
- email sending simulation

### Why?
Notifications should not be tightly coupled with the booking logic.

A dedicated notification service improves extensibility and would allow future integration with:
- SMTP servers
- real email providers
- AI agents
- intelligent automation systems

---

## 6. Pricing Service (Problem 2)

Implements dynamic pricing functionality.

### Responsibilities
- calculate ticket prices dynamically
- increase prices based on demand
- apply discounts for delays

### Why?
This feature was implemented as an optional improvement to demonstrate:
- additional business thinking
- service extensibility
- scalability of the architecture

---

# Design Principles Used

## SOLID Principles

The project was intentionally implemented following SOLID principles.

---

## Single Responsibility Principle (SRP)

Each class has only one clear responsibility.

Examples:
- controllers handle HTTP requests
- services contain business logic
- repositories handle persistence
- DTOs transfer data
- clients handle inter-service communication

This significantly improves:
- readability
- maintainability
- testing
- extensibility

---

## Open/Closed Principle (OCP)

Services are designed to be extendable without modifying existing logic.

Example:
- pricing logic can easily support additional rules
- notifications can support multiple channels

---

## Dependency Inversion Principle (DIP)

Business logic depends on abstractions rather than implementations.

Examples:
- repositories injected using Spring Dependency Injection
- Feign clients abstract external communication

---

# Domain-Driven Design (DDD)

The application structure follows Domain-Driven Design inspired organization.

Each microservice contains:
- application layer
- domain layer
- infrastructure layer

---

## Domain Layer

Contains:
- entities
- repositories
- enums
- core business rules

Examples:
- Train
- Booking
- Station
- ScheduleStop

---

## Application Layer

Contains:
- DTOs
- services
- use-case logic

The business workflows are implemented here.

---

## Infrastructure Layer

Contains:
- controllers
- security configuration
- Feign clients
- web configuration

This layer interacts with external systems.

---

# Bean Usage and Dependency Injection

The project heavily uses Spring Beans and Dependency Injection.

### Why?

This improves:
- loose coupling
- testability
- modularity
- cleaner object lifecycle management

Examples:
- services injected into controllers
- repositories injected into services
- Feign clients injected into services

This follows:
- Inversion of Control (IoC)
- Dependency Injection principles

---

# Database Design

Each microservice owns a separate PostgreSQL database.

### Why?

This follows microservice architecture best practices:
- independent persistence
- service isolation
- reduced coupling
- scalability

Databases used:
- auth_db
- ticket_db
- booking_db
- notification_db
- pricing_db

---

# Security

JWT authentication was implemented for secured endpoints.

### Why JWT?

JWT provides:
- stateless authentication
- scalability
- lightweight authorization
- easy integration between services

Passwords are encrypted using BCrypt.

---

# Problem 1 – Implemented Functionalities

Implemented:
- ticket booking
- overbooking prevention
- booking confirmations
- route searching
- direct routes
- routes with train change
- train administration
- route administration
- delay reporting
- customer notifications

---

# Problem 2 – Dynamic Pricing

An additional pricing service was implemented.

### Features
- demand-based price increases
- delay-based discounts
- dynamic calculation logic

### Why?

This demonstrates:
- extensibility of the architecture
- additional business reasoning
- independent service integration

---

# Future Improvements

The current implementation focuses primarily on backend engineering and Java architecture quality.

Potential future improvements:
- frontend implementation (React/Angular)
- real SMTP email integration
- AI-powered notification agent
- Copilot Studio intelligent assistant integration
- containerization with Docker
- service discovery
- Kubernetes deployment
- monitoring and logging
- caching
- asynchronous messaging with RabbitMQ/Kafka

The project intentionally focused on backend architecture quality rather than expanding into unrelated features, in order to remain aligned with the Java backend requirements of the assignment.

---

# Technologies Used

## Backend
- Java 17
- Spring Boot
- Spring Security
- Spring Data JPA
- Spring Cloud Gateway
- OpenFeign
- JWT
- PostgreSQL
- Maven

## Tools
- IntelliJ IDEA
- Postman
- pgAdmin
- GitHub

---

# Conclusion

This project was designed with emphasis on:
- clean architecture
- maintainability
- scalability
- proper separation of concerns
- backend engineering best practices

The implementation demonstrates understanding of:
- microservices architecture
- Spring ecosystem
- REST APIs
- JWT security
- DDD concepts
- SOLID principles
- distributed backend design

## Additional Implementation Notes

The project was intentionally kept focused on the Java backend requirements instead of overcomplicating the implementation with unnecessary technologies or features.

The main objective was to deliver:
- a clean architecture
- maintainable code
- scalable backend structure
- proper separation of concerns
- high code readability

Spring Boot was chosen because it provides:
- faster backend development
- clean dependency management
- simplified configuration
- built-in enterprise-ready features
- better organization of large-scale Java applications

The implementation intentionally prioritizes:
- backend engineering quality
- SOLID principles
- clean architecture
- proper layering
- maintainability
- extensibility

instead of adding unnecessary complexity unrelated to the assignment goals.

Although the system could be extended significantly further with:
- frontend development
- container orchestration
- advanced distributed communication
- asynchronous event streaming
- cloud deployment
- AI integrations

the project remained intentionally centered around the Java backend application requirements in order to maintain clarity, code quality, and architectural consistency.
