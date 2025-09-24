# Food Delivery Microservices - Question 3

A comprehensive food delivery application demonstrating microservices architecture with event sourcing, saga pattern, and service discovery.

## 🏗️ Architecture Overview

### Services
- **Eureka Server** (Port 8761) - Service Discovery
- **Restaurant Service** (Port 8081) - Event Sourcing implementation
- **Order Service** (Port 8082) - Saga orchestration
- **Delivery Service** (Port 8083) - Event handling
- **Frontend** (Port 3000) - React web application

### Design Patterns Implemented

#### 1. Event Sourcing
- **Restaurant Service** implements full event sourcing
- All state changes are stored as events
- Event store with replay capabilities
- Event versioning and correlation tracking

#### 2. Saga Pattern
- **Order Service** orchestrates the order processing saga
- Distributed transaction management across services
- Compensation actions for failure scenarios
- Saga state tracking and monitoring

#### 3. Service Discovery
- **Eureka Server** for dynamic service registration
- Services auto-register and discover each other
- Health checking and load balancing support

#### 4. Event-Driven Architecture
- Services communicate via Kafka events
- Asynchronous processing
- Event streaming and real-time updates

## 🚀 Quick Start

### Prerequisites
- Java 17+
- Maven 3.6+
- Node.js 16+
- Docker and Docker Compose

### Option 1: Start Everything (Recommended)
```bash
# Start all services and dependencies
start-all.bat
```

### Option 2: Manual Startup
```bash
# 1. Start Kafka
start-kafka.bat

# 2. Start backend services
start-backend.bat

# 3. Start frontend
start-frontend.bat
```

## 📋 Service Details

### Restaurant Service (Event Sourcing)
- **Entities**: Restaurant, MenuItem
- **Events**: RestaurantCreated, RestaurantStatusChanged, MenuItemAdded
- **Features**:
  - Create and manage restaurants
  - Add menu items
  - Event store with full history
  - Event replay capabilities

### Order Service (Saga Orchestration)
- **Entities**: Order, OrderItem, SagaTransaction
- **Saga Steps**:
  1. Validate Order
  2. Reserve Restaurant
  3. Assign Delivery
  4. Process Payment
  5. Confirm Order
- **Features**:
  - Order creation and management
  - Saga state machine
  - Compensation handling
  - Failure recovery

### Delivery Service (Event Handling)
- **Entities**: Delivery, Driver
- **Features**:
  - Driver management
  - Automatic driver assignment
  - Delivery tracking
  - Status updates via events

## 🖥️ Frontend Features

The React frontend provides a comprehensive interface to:

### Restaurant Management
- Create restaurants with full details
- Manage restaurant status (Active/Closed)
- Add menu items with pricing
- View event sourcing history
- Track correlation IDs

### Order Processing
- Create orders with multiple items
- Monitor saga execution steps
- View saga transaction states
- Handle order status changes
- Track compensation actions

### Delivery Operations
- Create and manage drivers
- View delivery assignments
- Track delivery status
- Monitor driver availability

### Real-time Monitoring
- View request/response payloads
- Monitor API calls in real-time
- Track event flows
- Debug saga executions

## 🔧 API Endpoints

### Restaurant Service (http://localhost:8081/api)
```
POST   /restaurants                    - Create restaurant
GET    /restaurants                    - Get all restaurants
GET    /restaurants/active             - Get active restaurants
PUT    /restaurants/{id}/status        - Update restaurant status
POST   /restaurants/{id}/menu-items    - Add menu item
GET    /restaurants/{id}/menu-items    - Get menu items
GET    /restaurants/{id}/events        - Get restaurant events
```

### Order Service (http://localhost:8082/api)
```
POST   /orders                         - Create order
GET    /orders                         - Get all orders
GET    /orders/{id}                    - Get order by ID
PUT    /orders/{id}/status            - Update order status
PUT    /orders/{id}/cancel            - Cancel order
GET    /orders/sagas                  - Get all sagas
GET    /orders/{id}/saga              - Get order sagas
```

### Delivery Service (http://localhost:8083/api)
```
GET    /deliveries                     - Get all deliveries
PUT    /deliveries/{id}/status        - Update delivery status
POST   /deliveries/drivers            - Create driver
GET    /deliveries/drivers            - Get all drivers
GET    /deliveries/status/{status}    - Get deliveries by status
```

## 📊 Monitoring URLs

- **Eureka Dashboard**: http://localhost:8761
- **Frontend Application**: http://localhost:3000
- **Kafka UI**: http://localhost:8090
- **H2 Console** (Restaurant): http://localhost:8081/h2-console
- **H2 Console** (Order): http://localhost:8082/h2-console
- **H2 Console** (Delivery): http://localhost:8083/h2-console

## 🔄 Kafka Topics

- `restaurant-events` - Restaurant domain events
- `restaurant-commands` - Restaurant command events
- `order-events` - Order domain events
- `delivery-events` - Delivery domain events
- `delivery-commands` - Delivery command events
- `payment-events` - Payment simulation events
- `payment-commands` - Payment command events

## 🧪 Testing the System

### 1. Create a Restaurant
```json
POST /api/restaurants
{
  "name": "Pizza Palace",
  "address": "123 Main St",
  "phone": "+1234567890",
  "email": "info@pizzapalace.com"
}
```

### 2. Add Menu Items
```json
POST /api/restaurants/1/menu-items
{
  "name": "Margherita Pizza",
  "description": "Classic pizza with tomato and mozzarella",
  "price": 12.99,
  "preparationTime": 15
}
```

### 3. Create an Order
```json
POST /api/orders
{
  "customerId": "customer-123",
  "restaurantId": 1,
  "deliveryAddress": "456 Oak Avenue",
  "items": [
    {
      "menuItemId": 1,
      "menuItemName": "Margherita Pizza",
      "price": 12.99,
      "quantity": 2
    }
  ]
}
```

### 4. Monitor Saga Execution
- Check saga status in the frontend
- View event flows in Kafka UI
- Track compensation if failures occur

## 🛠️ Technologies Used

### Backend
- **Spring Boot 3.2.0** - Microservices framework
- **Spring Cloud 2023.0.0** - Cloud-native patterns
- **Spring Data JPA** - Data persistence
- **Spring Kafka** - Event streaming
- **H2 Database** - In-memory database
- **Eureka Server/Client** - Service discovery
- **Spring Boot Actuator** - Monitoring and health checks

### Frontend
- **React 18** - UI framework
- **Axios** - HTTP client
- **Modern CSS** - Responsive design

### Infrastructure
- **Apache Kafka** - Event streaming platform
- **Docker Compose** - Container orchestration
- **Zookeeper** - Kafka coordination

## 🎯 Design Pattern Benefits

### Event Sourcing
- Complete audit trail of all changes
- Ability to rebuild state from events
- Temporal queries and point-in-time recovery
- Natural integration with event-driven architecture

### Saga Pattern
- Distributed transaction management
- Failure handling and compensation
- Long-running business processes
- Consistency in microservices architecture

### Service Discovery
- Dynamic service registration
- Automatic failover and load balancing
- Reduced configuration complexity
- Better scalability and resilience

## 🚨 Troubleshooting

### Services won't start
1. Check if ports are available (8761, 8081, 8082, 8083, 3000, 9092)
2. Ensure Docker is running for Kafka
3. Verify Java 17+ is installed
4. Check Maven installation

### Kafka connectivity issues
1. Ensure Docker Compose started successfully
2. Check Kafka UI at http://localhost:8090
3. Verify topics are created automatically
4. Check service logs for connection errors

### Frontend API errors
1. Ensure all backend services are running
2. Check service registration in Eureka
3. Verify CORS configuration
4. Check browser console for detailed errors

## 📈 Future Enhancements

- Database persistence (PostgreSQL/MySQL)
- Container deployment with Kubernetes
- API Gateway integration
- Distributed tracing (Zipkin/Jaeger)
- Circuit breaker pattern
- Event store optimization
- Real-time WebSocket updates
- Advanced monitoring and alerting
