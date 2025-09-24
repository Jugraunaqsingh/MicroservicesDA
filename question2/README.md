# Order Management System with CQRS Pattern

A microservices-based order management system implementing CQRS (Command Query Responsibility Segregation) pattern with separate databases and Bulkhead resilience pattern.

## Architecture Overview

This system demonstrates the following design patterns:

### 🏗️ **CQRS (Command Query Responsibility Segregation)**
- **Command Service** (Port 8081): Handles write operations (Create, Update, Delete orders)
- **Query Service** (Port 8082): Handles read operations (Get, Search, Filter orders)
- Separate data models optimized for their specific use cases

### 🗄️ **Database per Service**
- **Command Service**: Uses H2 in-memory database for transactional operations
- **Query Service**: Uses embedded MongoDB for optimized read operations
- Automatic synchronization between databases maintains data consistency

### 🛡️ **Bulkhead Pattern (Resilience4j)**
- Isolates services under heavy load
- Prevents cascade failures
- Configured with different thresholds for read/write operations
- Fallback mechanisms for service unavailability

### 🌐 **API Gateway**
- Single entry point for all requests (Port 8080)
- Circuit breaker pattern implementation
- Request routing and load balancing
- Rate limiting and monitoring

## Services Architecture

```
┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│   React Frontend │    │   API Gateway   │    │                 │
│   Port: 3000     │◄──►│   Port: 8080    │◄──►│   Command       │
└─────────────────┘    └─────────────────┘    │   Service       │
                                │              │   Port: 8081    │
                                │              │   (H2 Database) │
                                │              └─────────────────┘
                                │                        │
                                │                        │ Sync
                                │                        ▼
                                │              ┌─────────────────┐
                                └─────────────►│   Query         │
                                               │   Service       │
                                               │   Port: 8082    │
                                               │   (MongoDB)     │
                                               └─────────────────┘
```

## Features

### 📝 **Command Operations** (Write)
- Create new orders
- Update order status
- Cancel orders
- Bulkhead protection with max 10 concurrent calls

### 🔍 **Query Operations** (Read)
- Get all orders
- Search orders by customer/product name
- Filter by status, amount range, date range
- Get recent orders
- Bulkhead protection with max 15 concurrent calls

### 🎯 **UI Features**
- Real-time API response viewer
- Interactive forms for all operations
- Sample data generation
- Stress testing capabilities
- Beautiful Bootstrap-based interface

## Technology Stack

### Backend
- **Java 17**
- **Spring Boot 3.1.5**
- **Spring Data JPA** (H2 Database)
- **Spring Data MongoDB** (Embedded MongoDB)
- **Resilience4j** (Bulkhead, Circuit Breaker)
- **Spring Cloud Gateway**
- **Spring Boot Actuator**

### Frontend
- **React 18**
- **Bootstrap 5**
- **Axios** for API calls
- **React Bootstrap** components

## Quick Start

### 🚀 **Option 1: Start Everything**
```bash
# Run this in the question2 directory
start-all.bat
```
This will start all services and the frontend. Wait 30-60 seconds for all services to fully initialize.

### 🔧 **Option 2: Start Backend Only**
```bash
start-backend-only.bat
```

### 🌐 **Option 3: Start Frontend Only**
```bash
start-frontend-only.bat
```

### 📊 **Option 4: Test Endpoints**
```bash
test-endpoints.bat
```

## Service URLs

| Service | URL | Description |
|---------|-----|-------------|
| **Frontend** | http://localhost:3000 | React application |
| **API Gateway** | http://localhost:8080 | Gateway for all API calls |
| **Command Service** | http://localhost:8081 | Write operations |
| **Query Service** | http://localhost:8082 | Read operations |
| **H2 Console** | http://localhost:8081/h2-console | Command database console |

### H2 Database Console Access
- **URL**: `jdbc:h2:mem:ordercommanddb`
- **Username**: `sa`
- **Password**: `password`

## API Endpoints

### Command Service (Write Operations)
```http
POST   /api/commands/orders              # Create order
PUT    /api/commands/orders/{id}/status  # Update order status
DELETE /api/commands/orders/{id}         # Cancel order
GET    /api/commands/orders/health       # Health check
```

### Query Service (Read Operations)
```http
GET /api/queries/orders                           # Get all orders
GET /api/queries/orders/{id}                      # Get order by ID
GET /api/queries/orders/customer/{name}           # Get orders by customer
GET /api/queries/orders/status/{status}           # Get orders by status
GET /api/queries/orders/search?q={term}           # Search orders
GET /api/queries/orders/recent                    # Get recent orders
GET /api/queries/orders/amount-range?min=X&max=Y  # Get orders by amount
GET /api/queries/orders/health                    # Health check
```

## Testing the Bulkhead Pattern

### 🔥 **Stress Testing**
1. Open the frontend at http://localhost:3000
2. Go to the "Commands" tab
3. Use the "Stress Test (10 Orders)" button
4. Monitor the API responses in the right panel
5. Some requests should trigger the bulkhead fallback

### 📈 **Monitoring**
- **Actuator Endpoints**: Available on all services at `/actuator`
- **Health Checks**: `/actuator/health`
- **Metrics**: `/actuator/metrics`
- **Gateway Routes**: http://localhost:8080/actuator/gateway/routes

## Design Pattern Details

### CQRS Implementation
- **Separation of Concerns**: Write and read operations use different services
- **Optimized Data Models**: Command side focuses on transactions, query side on reads
- **Eventual Consistency**: Automatic synchronization ensures data consistency

### Bulkhead Configuration
```yaml
resilience4j:
  bulkhead:
    instances:
      orderCommand:
        max-concurrent-calls: 10    # Write operations
      orderQuery:
        max-concurrent-calls: 15    # Read operations
```

### Database per Service
- **Command Service**: Relational model for ACID transactions
- **Query Service**: Document model for flexible queries and performance

## Sample API Calls

### Create Order
```bash
curl -X POST "http://localhost:8081/api/commands/orders" \
  -H "Content-Type: application/json" \
  -d '{
    "customerName": "John Doe",
    "productName": "Laptop",
    "quantity": 1,
    "price": 999.99
  }'
```

### Get All Orders
```bash
curl -X GET "http://localhost:8082/api/queries/orders"
```

### Search Orders
```bash
curl -X GET "http://localhost:8082/api/queries/orders/search?q=John"
```

### Update Order Status
```bash
curl -X PUT "http://localhost:8081/api/commands/orders/1/status" \
  -H "Content-Type: application/json" \
  -d '{"status": "SHIPPED"}'
```

## Development Notes

### Prerequisites
- **Java 17** or higher
- **Maven 3.6+**
- **Node.js 14+** and **npm**

### Building Services
```bash
# Build all Maven projects
cd order-command-service && mvn clean package
cd ../order-query-service && mvn clean package
cd ../api-gateway && mvn clean package

# Install frontend dependencies
cd ../order-frontend && npm install
```

### Manual Startup
```bash
# Terminal 1: Command Service
cd order-command-service && mvn spring-boot:run

# Terminal 2: Query Service  
cd order-query-service && mvn spring-boot:run

# Terminal 3: API Gateway
cd api-gateway && mvn spring-boot:run

# Terminal 4: Frontend
cd order-frontend && npm start
```

## Troubleshooting

### Common Issues
1. **Port Already in Use**: Make sure ports 3000, 8080, 8081, 8082 are available
2. **MongoDB Connection**: The embedded MongoDB should start automatically
3. **Service Sync Issues**: Wait for all services to fully start before testing
4. **Bulkhead Not Triggering**: Increase the load by using the stress test buttons

### Logs
Each service runs in its own console window showing detailed logs including:
- Request/response details
- Bulkhead activation
- Circuit breaker status
- Database operations

## Architecture Benefits

1. **Scalability**: Read and write operations can be scaled independently
2. **Resilience**: Bulkhead pattern prevents cascade failures
3. **Performance**: Optimized databases for specific use cases
4. **Maintainability**: Clear separation of concerns
5. **Monitoring**: Comprehensive observability with Actuator endpoints
