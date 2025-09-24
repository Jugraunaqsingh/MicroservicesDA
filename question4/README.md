# Online Examination Platform - Question 4

A microservices-based online examination platform implementing resilience patterns for high availability.

## Architecture

### Services
- **Question Service** (Port 8081) - Circuit Breaker Pattern
- **Result Service** (Port 8082) - Bulkhead Pattern  
- **User Service** (Port 8083) - Retry Pattern
- **Frontend** (Port 3000) - React application for testing

### Resilience Patterns Implemented

#### 1. Circuit Breaker Pattern (Question Service)
- **Purpose**: Prevents cascading failures by failing fast when service is unavailable
- **Configuration**: 
  - Failure rate threshold: 50%
  - Sliding window: 10 calls
  - Wait duration in open state: 5 seconds
- **Fallback**: Returns default "service unavailable" message

#### 2. Bulkhead Pattern (Result Service)
- **Purpose**: Isolates resources to prevent failure in one area affecting others
- **Implementation**: 
  - Thread pool bulkhead for async operations (exam submission, report generation)
  - Semaphore bulkhead for sync operations (queries)
- **Configuration**:
  - Max concurrent calls: 10
  - Thread pool size: 3-5 threads

#### 3. Retry Pattern (User Service)
- **Purpose**: Handles transient failures by automatically retrying failed operations
- **Configuration**:
  - Max attempts: 3
  - Wait duration: 1 second
  - Exponential backoff multiplier: 2

## Dependencies Used
- Spring Web
- Spring Boot DevTools  
- Resilience4j
- Spring Boot Actuator

## Quick Start

### Start All Services
```bash
start-all.bat
```

### Start Backend Only
```bash
start-backend-only.bat
```

### Start Frontend Only
```bash
start-frontend-only.bat
```

## Service URLs

### Application Endpoints
- Question Service: http://localhost:8081/api/questions
- Result Service: http://localhost:8082/api/results
- User Service: http://localhost:8083/api/users
- Frontend: http://localhost:3000

### Health Endpoints
- Question Service: http://localhost:8081/api/questions/health
- Result Service: http://localhost:8082/api/results/health
- User Service: http://localhost:8083/api/users/health

### Actuator Endpoints (Monitoring)
- Circuit Breaker: http://localhost:8081/actuator/circuitbreakers
- Bulkhead: http://localhost:8082/actuator/bulkheads
- Retry: http://localhost:8083/actuator/retries

## Testing Resilience Patterns

### Circuit Breaker Testing
1. Call Question Service APIs multiple times
2. Service randomly fails ~30% of time to trigger circuit breaker
3. Observe fallback responses when circuit is open

### Bulkhead Testing  
1. Submit multiple exams simultaneously
2. Generate detailed reports concurrently
3. Observe thread pool isolation preventing resource exhaustion

### Retry Testing
1. Call User Service APIs
2. Service randomly fails to simulate transient errors
3. Observe automatic retries with exponential backoff

## Frontend Features

The React frontend provides:
- Interactive testing of all service endpoints
- Real-time payload viewing (request/response)
- Visual status indicators for service health
- Easy switching between different resilience pattern demonstrations

## Notes

- Services simulate failures randomly to demonstrate resilience patterns
- All patterns are configured with Resilience4j
- Actuator endpoints provide real-time monitoring of pattern metrics
- Frontend displays both successful and failed responses with proper error handling
