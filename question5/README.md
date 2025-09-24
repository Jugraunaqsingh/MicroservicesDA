# Healthcare Portal - Microservices Architecture

A healthcare portal implementation demonstrating microservices architecture with CQRS, API Gateway, and Event Sourcing patterns.

## Architecture Overview

### Design Patterns Implemented

1. **CQRS (Command Query Responsibility Segregation)**
   - Patient Service separates command operations (create, update, delete) from query operations
   - Separate service classes for commands and queries
   - Different DTOs for command and query operations

2. **API Gateway**
   - Centralized entry point for all client requests
   - Routes requests to appropriate microservices
   - Handles cross-cutting concerns like CORS
   - Circuit breaker pattern for fault tolerance

3. **Event Sourcing**
   - Appointment Service stores all state changes as events
   - Current state rebuilt from event history
   - Complete audit trail of all appointment changes
   - Immutable event log

### Services

#### API Gateway (Port 8080)
- **Technology**: Spring Cloud Gateway
- **Purpose**: Routes requests and provides unified API entry point
- **Routes**:
  - `/api/patients/**` → Patient Service (8081)
  - `/api/appointments/**` → Appointment Service (8082)

#### Patient Service (Port 8081)
- **Technology**: Spring Boot + Spring Data JPA + H2 Database
- **Pattern**: CQRS
- **Features**:
  - Patient record management
  - Separate command and query services
  - In-memory H2 database
  - RESTful API endpoints

#### Appointment Service (Port 8082)
- **Technology**: Spring Boot + Spring Data JPA + H2 Database
- **Pattern**: Event Sourcing
- **Features**:
  - Appointment scheduling and management
  - Event-based state management
  - Complete appointment history
  - Status updates and cancellations

#### Frontend (Port 3000)
- **Technology**: React.js
- **Features**:
  - Patient management interface
  - Appointment scheduling
  - Real-time payload viewer
  - Clean, responsive UI

## Dependencies Used

### Backend Dependencies
- **Spring Web**: RESTful web services
- **Spring Cloud Gateway**: API Gateway implementation
- **Spring Data JPA**: Data persistence layer
- **Spring Boot DevTools**: Development tools
- **Spring Boot Actuator**: Monitoring and management
- **H2 Database**: In-memory database

### Frontend Dependencies
- **React**: User interface library
- **React Scripts**: Build tools and development server

## Quick Start

### Prerequisites
- Java 17 or higher
- Maven 3.6+
- Node.js 16+
- npm 8+

### Installation

1. **Install Frontend Dependencies**
   ```bash
   ./install-dependencies.bat
   ```

2. **Start All Services**
   ```bash
   ./start-all.bat
   ```

### Manual Start

1. **Start API Gateway**
   ```bash
   cd api-gateway
   mvn spring-boot:run
   ```

2. **Start Patient Service**
   ```bash
   cd patient-service
   mvn spring-boot:run
   ```

3. **Start Appointment Service**
   ```bash
   cd appointment-service
   mvn spring-boot:run
   ```

4. **Start Frontend**
   ```bash
   cd healthcare-frontend
   npm install
   npm start
   ```

## Usage

### Access Points
- **Frontend Application**: http://localhost:3000
- **API Gateway**: http://localhost:8080
- **Patient Service**: http://localhost:8081
- **Appointment Service**: http://localhost:8082

### API Endpoints

#### Patient Service (via API Gateway)
- `GET /api/patients` - Get all patients
- `GET /api/patients/{id}` - Get patient by ID
- `POST /api/patients` - Create new patient
- `PUT /api/patients/{id}` - Update patient
- `DELETE /api/patients/{id}` - Delete patient

#### Appointment Service (via API Gateway)
- `GET /api/appointments` - Get all appointments
- `GET /api/appointments/{id}` - Get appointment by ID
- `POST /api/appointments` - Schedule new appointment
- `PUT /api/appointments/{id}/status` - Update appointment status
- `DELETE /api/appointments/{id}` - Cancel appointment
- `GET /api/appointments/{id}/history` - Get appointment event history

### Frontend Features

1. **Patient Management**
   - Add new patients with personal and medical information
   - View all patients in a clean list format
   - Edit existing patient records
   - Delete patient records

2. **Appointment Management**
   - Schedule appointments with existing patients
   - View all scheduled appointments
   - Update appointment status (complete/cancel)
   - View complete event history for appointments

3. **Payload Viewer**
   - Real-time display of API request/response payloads
   - Detailed HTTP information (method, URL, status, headers)
   - Formatted JSON display
   - Collapsible interface

## Database Access

### H2 Console Access
- **Patient Service H2**: http://localhost:8081/h2-console
- **Appointment Service H2**: http://localhost:8082/h2-console

**Connection Details:**
- JDBC URL: `jdbc:h2:mem:patientdb` (Patient) / `jdbc:h2:mem:appointmentdb` (Appointment)
- Username: `sa`
- Password: `password`

## Monitoring

### Actuator Endpoints
- **API Gateway Health**: http://localhost:8080/actuator/health
- **Patient Service Health**: http://localhost:8081/actuator/health
- **Appointment Service Health**: http://localhost:8082/actuator/health

## Design Pattern Details

### CQRS Implementation
The Patient Service demonstrates CQRS by:
- Separating `PatientCommandService` for write operations
- Separating `PatientQueryService` for read operations
- Using different DTOs (`PatientCommand` vs `PatientQuery`)
- Independent scaling of read and write operations

### Event Sourcing Implementation
The Appointment Service demonstrates Event Sourcing by:
- Storing all changes as events in `AppointmentEvent` table
- Rebuilding current state from event history
- Maintaining complete audit trail
- Supporting temporal queries and state replay

### API Gateway Implementation
The API Gateway provides:
- Centralized routing configuration
- Cross-cutting concerns (CORS, circuit breaker)
- Service discovery and load balancing
- Fallback mechanisms for service failures

## Sample Data

The application starts with empty databases. Use the frontend to:
1. Create patients first
2. Schedule appointments for existing patients
3. Update appointment statuses
4. View event history

## Troubleshooting

### Common Issues

1. **Port Already in Use**
   - Check if services are already running
   - Kill existing processes or change ports in configuration

2. **Frontend Build Issues**
   - Run `npm install` in healthcare-frontend directory
   - Clear npm cache: `npm cache clean --force`

3. **Database Connection Issues**
   - H2 databases are in-memory and reset on restart
   - Check application.yml for correct database configuration

### Logs
- Each service runs in its own command window
- Check individual windows for service-specific logs
- Enable DEBUG logging in application.yml if needed
