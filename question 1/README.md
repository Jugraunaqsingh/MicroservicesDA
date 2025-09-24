# Banking Microservices System

This project implements a local banking system with microservices architecture featuring:
- **Account Service**: Manages customer accounts and balances
- **Transaction Service**: Handles financial transactions
- **API Gateway**: Unified entry point with circuit breaker and rate limiting

## Architecture

```
Client → Frontend (Port 3000) → API Gateway (Port 8083) → Account Service (Port 8081)
                                                        → Transaction Service (Port 8082)
```

## Design Patterns Implemented

### 1. API Gateway Pattern
- Single entry point for all client requests
- Route management and load balancing
- Cross-cutting concerns (logging, security, etc.)

### 2. Circuit Breaker Pattern (Resilience4j)
- Prevents cascade failures
- Automatic fallback responses when services are down
- Configurable failure thresholds and recovery times

### 3. Rate Limiting Pattern
- Protects services from overload
- Configurable request limits per time window
- Redis-based distributed rate limiting (falls back to in-memory)

## Features

### Account Service (Port 8081)
- Get all accounts: `GET /api/accounts`
- Get account by ID: `GET /api/accounts/{id}`
- Create account: `POST /api/accounts`
- Get account balance: `GET /api/accounts/{id}/balance`
- Update balance: `PUT /api/accounts/{id}/balance`
- Health check: `GET /api/accounts/health`

### Transaction Service (Port 8082)
- Get all transactions: `GET /api/transactions`
- Get transaction by ID: `GET /api/transactions/{id}`
- Get transactions by account: `GET /api/transactions/account/{accountId}`
- Create transaction: `POST /api/transactions`
- Transfer funds: `POST /api/transactions/transfer`
- Health check: `GET /api/transactions/health`

### API Gateway (Port 8083)
- Routes requests to appropriate services
- Circuit breaker protection with fallback responses
- Rate limiting (10 requests/second, burst 20)
- Global request/response logging
- Health monitoring: `GET /actuator/health`
- Circuit breaker metrics: `GET /actuator/circuitbreakers`

## Prerequisites

- Java 17+
- Maven 3.6+
- Node.js 16+ and npm
- Redis (optional - for distributed rate limiting)

## Quick Start

### Option 1: Using the Web Dashboard (Recommended)

1. **Start all backend services:**
```bash
start-all.bat
```

2. **Start the frontend dashboard:**
```bash
cd banking-frontend
npm start
```

3. **Open your browser:**
   - Frontend Dashboard: http://localhost:3000
   - API Gateway: http://localhost:8083

The dashboard provides a complete testing interface with:
- Visual API testing for all endpoints
- Real-time request/response payload viewing
- Pre-built test scenarios
- Circuit breaker and rate limiting tests

### Option 2: Run with Maven (Backend Only)

1. **Start Account Service**
```bash
cd account-service
mvn spring-boot:run
```

2. **Start Transaction Service** (in new terminal)
```bash
cd transaction-service
mvn spring-boot:run
```

3. **Start API Gateway** (in new terminal)
```bash
cd api-gateway
mvn spring-boot:run
```

### Option 2: Build and Run JARs

1. **Build all services**
```bash
# Account Service
cd account-service
mvn clean package
java -jar target/account-service-0.0.1-SNAPSHOT.jar

# Transaction Service (new terminal)
cd transaction-service
mvn clean package
java -jar target/transaction-service-0.0.1-SNAPSHOT.jar

# API Gateway (new terminal)
cd api-gateway
mvn clean package
java -jar target/api-gateway-0.0.1-SNAPSHOT.jar
```

## Testing the System

### 1. Health Checks
```bash
# Through API Gateway
curl http://localhost:8083/api/accounts/health
curl http://localhost:8083/api/transactions/health

# Direct service calls
curl http://localhost:8081/api/accounts/health
curl http://localhost:8082/api/transactions/health
```

### 2. Account Operations
```bash
# Get all accounts
curl http://localhost:8083/api/accounts

# Get specific account
curl http://localhost:8083/api/accounts/1

# Create new account
curl -X POST http://localhost:8083/api/accounts \
  -H "Content-Type: application/json" \
  -d '{
    "accountNumber": "ACC004",
    "accountHolderName": "Test User",
    "balance": 1000,
    "accountType": "SAVINGS"
  }'
```

### 3. Transaction Operations
```bash
# Get all transactions
curl http://localhost:8083/api/transactions

# Transfer funds
curl -X POST http://localhost:8083/api/transactions/transfer \
  -H "Content-Type: application/json" \
  -d '{
    "fromAccountId": "1",
    "toAccountId": "2",
    "amount": 50,
    "description": "Test transfer"
  }'
```

### 4. Test Circuit Breaker
```bash
# Stop Account Service and try to access it
curl http://localhost:8083/api/accounts
# Should return fallback response
```

### 5. Test Rate Limiting
```bash
# Send multiple rapid requests (more than 10/second)
for i in {1..15}; do curl http://localhost:8083/api/accounts & done
# Some requests should be rate limited
```

## Monitoring

### Application Health
- API Gateway: http://localhost:8083/actuator/health
- Account Service: http://localhost:8081/actuator/health
- Transaction Service: http://localhost:8082/actuator/health

### Circuit Breaker Status
- http://localhost:8083/actuator/circuitbreakers

### Metrics
- http://localhost:8083/actuator/metrics
- http://localhost:8081/actuator/metrics
- http://localhost:8082/actuator/metrics

## Configuration

### Circuit Breaker Settings
- Sliding window size: 10 requests
- Failure rate threshold: 50%
- Wait duration in open state: 5 seconds
- Timeout duration: 4 seconds

### Rate Limiting Settings
- Requests per second: 10
- Burst capacity: 20
- Time window: 1 second

## Sample Data

### Pre-loaded Accounts
- ID: 1, Account: ACC001, Name: John Doe, Balance: $1000.00
- ID: 2, Account: ACC002, Name: Jane Smith, Balance: $2500.00
- ID: 3, Account: ACC003, Name: Bob Johnson, Balance: $500.00

### Pre-loaded Transactions
- TX001: Transfer $100 from Account 1 to Account 2
- TX002: Transfer $250 from Account 2 to Account 3

## Troubleshooting

### Common Issues

1. **Port already in use**
   - Make sure ports 8080, 8081, 8082 are available
   - Kill existing processes: `netstat -ano | findstr :8080`

2. **Redis connection issues**
   - Rate limiting will fall back to in-memory if Redis is unavailable
   - Install Redis locally or use Docker: `docker run -d -p 6379:6379 redis`

3. **Services not starting**
   - Check Java version: `java -version` (should be 17+)
   - Check Maven: `mvn -version`
   - Verify port availability

### Logs Location
- Console logs show real-time activity
- Check application logs for detailed debugging information

## Next Steps

1. Add authentication and authorization
2. Implement database persistence
3. Add service discovery (Eureka)
4. Implement distributed tracing
5. Add comprehensive test suites
6. Deploy to containerized environment (Docker/Kubernetes)
