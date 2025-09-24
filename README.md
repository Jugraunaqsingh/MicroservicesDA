# Microservices Design Patterns - DA3 Solutions

A comprehensive collection of microservices architecture implementations demonstrating various design patterns and best practices.

## 🎯 Overview

This repository contains solutions to 5 different microservices architecture questions, each implementing specific design patterns and demonstrating real-world scenarios. Each solution is a complete, working application with both backend services and frontend interfaces.

## 📁 Repository Structure

```
microservicesDA3/
├── question 1/          # Banking System - API Gateway, Circuit Breaker, Rate Limiting
├── question2/           # Order Management - CQRS, Bulkhead Pattern
├── question3/           # Food Delivery - Event Sourcing, Saga Pattern, Service Discovery
├── question4/           # Examination Platform - Resilience Patterns
├── question5/           # Healthcare Portal - CQRS, API Gateway, Event Sourcing
└── README.md           # This file
```

## 🏗️ Solutions Summary

### [Question 1: Banking Microservices System](./question%201/)
**Technologies**: Spring Boot, Spring Cloud Gateway, Resilience4j, React  
**Patterns**: API Gateway, Circuit Breaker, Rate Limiting  
**Ports**: Gateway(8083), Account(8081), Transaction(8082), Frontend(3000)

A local banking system implementing:
- ✅ **API Gateway Pattern** - Unified entry point with routing
- ✅ **Circuit Breaker Pattern** - Resilience4j implementation
- ✅ **Rate Limiting** - Redis-based distributed rate limiting
- 🌐 **React Frontend** - Complete testing dashboard

### [Question 2: Order Management with CQRS](./question2/)
**Technologies**: Spring Boot, H2, MongoDB, Resilience4j, React  
**Patterns**: CQRS, Bulkhead, Database per Service  
**Ports**: Gateway(8080), Command(8081), Query(8082), Frontend(3000)

Order management system featuring:
- ✅ **CQRS Pattern** - Separate command and query services
- ✅ **Bulkhead Pattern** - Resource isolation with Resilience4j
- ✅ **Database per Service** - H2 for commands, MongoDB for queries
- 🔄 **Data Synchronization** - Automatic sync between databases

### [Question 3: Food Delivery Platform](./question3/)
**Technologies**: Spring Boot, Kafka, Eureka, React, Docker  
**Patterns**: Event Sourcing, Saga, Service Discovery  
**Ports**: Eureka(8761), Restaurant(8081), Order(8082), Delivery(8083), Frontend(3000)

Comprehensive food delivery system with:
- ✅ **Event Sourcing** - Complete event history in Restaurant Service
- ✅ **Saga Pattern** - Distributed transaction orchestration
- ✅ **Service Discovery** - Eureka server implementation
- 📡 **Event-Driven Architecture** - Kafka event streaming

### [Question 4: Online Examination Platform](./question4/)
**Technologies**: Spring Boot, Resilience4j, React  
**Patterns**: Circuit Breaker, Bulkhead, Retry  
**Ports**: Question(8081), Result(8082), User(8083), Frontend(3000)

Resilience-focused examination platform:
- ✅ **Circuit Breaker** - Failure prevention in Question Service
- ✅ **Bulkhead Pattern** - Resource isolation in Result Service
- ✅ **Retry Pattern** - Transient failure handling in User Service
- 📊 **Monitoring** - Comprehensive Actuator endpoints

### [Question 5: Healthcare Portal](./question5/)
**Technologies**: Spring Boot, Spring Cloud Gateway, H2, React  
**Patterns**: CQRS, API Gateway, Event Sourcing  
**Ports**: Gateway(8080), Patient(8081), Appointment(8082), Frontend(3000)

Healthcare management system implementing:
- ✅ **CQRS** - Command/Query separation in Patient Service
- ✅ **API Gateway** - Spring Cloud Gateway implementation
- ✅ **Event Sourcing** - Appointment state management via events
- 🏥 **Healthcare Domain** - Patient and appointment management

## 🚀 Quick Start Guide

### Prerequisites
- **Java 17+** ☕
- **Maven 3.6+** 📦
- **Node.js 16+** 🟢
- **Docker** 🐳 (for Question 3)
- **Git** 📝

### Running Any Solution

Each question directory contains startup scripts:

```bash
# Navigate to any question directory
cd "question 1"    # or question2, question3, etc.

# Start everything (recommended)
start-all.bat

# Or start components separately
start-backend-only.bat
start-frontend-only.bat
```

### Testing

Every solution includes:
- 🌐 **React Frontend** - Interactive testing interface
- 📡 **API Endpoints** - RESTful services
- 🔍 **Health Checks** - Service monitoring
- 📊 **Actuator Endpoints** - Metrics and monitoring

## 🎨 Design Patterns Implemented

| Pattern | Question 1 | Question 2 | Question 3 | Question 4 | Question 5 |
|---------|------------|------------|------------|------------|------------|
| **API Gateway** | ✅ | ✅ | ❌ | ❌ | ✅ |
| **Circuit Breaker** | ✅ | ❌ | ❌ | ✅ | ✅ |
| **Rate Limiting** | ✅ | ❌ | ❌ | ❌ | ❌ |
| **CQRS** | ❌ | ✅ | ❌ | ❌ | ✅ |
| **Bulkhead** | ❌ | ✅ | ❌ | ✅ | ❌ |
| **Event Sourcing** | ❌ | ❌ | ✅ | ❌ | ✅ |
| **Saga Pattern** | ❌ | ❌ | ✅ | ❌ | ❌ |
| **Service Discovery** | ❌ | ❌ | ✅ | ❌ | ❌ |
| **Retry Pattern** | ❌ | ❌ | ❌ | ✅ | ❌ |

## 🛠️ Technology Stack

### Backend Technologies
- **Spring Boot 3.x** - Core framework
- **Spring Cloud** - Cloud-native patterns
- **Spring Data JPA** - Data persistence
- **Spring Cloud Gateway** - API Gateway
- **Resilience4j** - Resilience patterns
- **Apache Kafka** - Event streaming
- **Eureka Server** - Service discovery
- **H2 Database** - In-memory database
- **MongoDB** - Document database

### Frontend Technologies
- **React 18** - UI framework
- **Axios** - HTTP client
- **Bootstrap** - CSS framework
- **Modern CSS** - Responsive design

### DevOps & Tools
- **Maven** - Build automation
- **Docker Compose** - Container orchestration
- **Spring Boot Actuator** - Monitoring
- **H2 Console** - Database management

## 📊 Architecture Comparison

| Aspect | Question 1 | Question 2 | Question 3 | Question 4 | Question 5 |
|--------|------------|------------|------------|------------|------------|
| **Services** | 3 services | 3 services | 4 services | 3 services | 3 services |
| **Database** | In-memory | H2 + MongoDB | H2 (all) | H2 (all) | H2 (all) |
| **Messaging** | REST only | REST only | Kafka | REST only | REST only |
| **Frontend** | React | React | React | React | React |
| **Complexity** | Medium | High | Very High | Medium | Medium |

## 🎓 Learning Outcomes

After exploring these solutions, you will understand:

### Architectural Patterns
- ✅ How to design microservices architecture
- ✅ When to apply specific design patterns
- ✅ Trade-offs between different approaches
- ✅ Service decomposition strategies

### Resilience & Reliability
- ✅ Circuit breaker implementation
- ✅ Bulkhead pattern for resource isolation
- ✅ Retry mechanisms for transient failures
- ✅ Rate limiting for service protection

### Data Management
- ✅ CQRS pattern implementation
- ✅ Event sourcing for audit trails
- ✅ Database per service pattern
- ✅ Data consistency in distributed systems

### Communication Patterns
- ✅ Synchronous vs asynchronous communication
- ✅ Event-driven architecture
- ✅ API Gateway as single entry point
- ✅ Service discovery mechanisms

### Distributed Transactions
- ✅ Saga pattern for long-running transactions
- ✅ Compensation mechanisms
- ✅ Event orchestration vs choreography

## 📚 Documentation

Each solution includes:
- 📖 **Detailed README** - Architecture and setup guide
- 🔧 **API Documentation** - Endpoint specifications
- 🧪 **Testing Guide** - How to test all features
- 🚨 **Troubleshooting** - Common issues and solutions
- 📊 **Monitoring Guide** - Health checks and metrics

## 🤝 Contributing

This repository represents academic solutions for Design and Analysis 3 coursework. Each implementation follows best practices and includes comprehensive testing capabilities.

## 📞 Support

Each question directory contains detailed documentation including:
- Setup instructions
- API endpoints
- Testing procedures
- Troubleshooting guides
- Architecture explanations

## 🏆 Features Highlight

- ✅ **Complete Working Solutions** - Every question is fully functional
- ✅ **Interactive Frontends** - React-based testing interfaces
- ✅ **Real-world Patterns** - Industry-standard design patterns
- ✅ **Comprehensive Testing** - Built-in testing capabilities
- ✅ **Detailed Documentation** - Extensive guides and explanations
- ✅ **Monitoring & Observability** - Health checks and metrics
- ✅ **Easy Setup** - Automated startup scripts
- ✅ **Cross-platform** - Works on Windows, Mac, Linux

---

**🎯 Perfect for**: Learning microservices architecture, understanding design patterns, academic projects, and real-world implementation examples.

**📝 Note**: Each solution is self-contained and can be run independently. Start with Question 1 for basic patterns and progress to Question 3 for advanced patterns like Event Sourcing and Saga.
