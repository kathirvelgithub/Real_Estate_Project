# Real Estate Microservices - Docker Environment

## Overview
This Docker Compose configuration sets up a complete Real Estate microservices architecture with:

- **7 Spring Boot Microservices**
- **5 PostgreSQL Databases**
- **Redis Cache**
- **Service Discovery (Eureka)**
- **API Gateway**
- **Database Administration (Adminer)**

## Architecture

### Services
- **Eureka Server** (Port 8761) - Service Discovery
- **API Gateway** (Port 8080) - Entry point with authentication
- **Auth Service** (Port 8084) - JWT Authentication & User management
- **Customer Service** (Port 8085) - Customer profile management
- **Agent Service** (Port 8082) - Real estate agent management
- **Property Service** (Port 8081) - Property listings with Redis caching
- **Book Service** (Port 8083) - Booking management

### Databases
- **auth-db** (Port 5432) - Authentication data
- **customer-db** (Port 5433) - Customer data
- **agent-db** (Port 5434) - Agent data
- **property-db** (Port 5435) - Property data
- **book-db** (Port 5436) - Booking data

### Infrastructure
- **Redis** (Port 6379) - Caching layer
- **Adminer** (Port 8090) - Database administration UI

## Quick Start

### Prerequisites
- Docker Desktop installed and running
- PowerShell (for Windows startup script)
- JDK 17+ (for local development)

### Startup Options

#### Option 1: Automated Startup (Recommended)
```powershell
.\docker-startup.ps1
```

#### Option 2: Manual Startup
1. Build all services:
   ```powershell
   # In each service directory
   .\mvnw.cmd clean package -DskipTests
   ```

2. Start Docker Compose:
   ```bash
   docker-compose up -d
   ```

3. Check service health:
   ```bash
   docker-compose ps
   ```

## Service URLs

| Service | URL | Description |
|---------|-----|-------------|
| Eureka Server | http://localhost:8761 | Service discovery dashboard |
| API Gateway | http://localhost:8080 | Main entry point |
| Auth Service | http://localhost:8084 | Authentication endpoints |
| Customer Service | http://localhost:8085 | Customer management |
| Agent Service | http://localhost:8082 | Agent management |
| Property Service | http://localhost:8081 | Property listings |
| Book Service | http://localhost:8083 | Booking management |
| Adminer | http://localhost:8090 | Database admin UI |

## API Gateway Routes

All requests should go through the API Gateway (http://localhost:8080):

- **Authentication**: `/api/auth/**` → Auth Service
- **Customers**: `/api/customers/**` → Customer Service (requires auth)
- **Agents**: `/api/agents/**` → Agent Service (requires auth)
- **Properties**: `/api/properties/**` → Property Service (requires auth)
- **Bookings**: `/api/bookings/**` → Book Service (requires auth)

## Database Access

### Via Adminer (Web UI)
1. Go to http://localhost:8090
2. Use these connection details:
   - **System**: PostgreSQL
   - **Server**: Choose from `auth-db`, `customer-db`, `agent-db`, `property-db`, `book-db`
   - **Username**: `postgres`
   - **Password**: `password`
   - **Database**: `[service]_db` (e.g., `auth_db`, `customer_db`)

### Direct Database Connections
```bash
# Auth DB
docker exec -it real-estate-auth-db psql -U postgres -d auth_db

# Customer DB
docker exec -it real-estate-customer-db psql -U postgres -d customer_db

# Agent DB
docker exec -it real-estate-agent-db psql -U postgres -d agent_db

# Property DB
docker exec -it real-estate-property-db psql -U postgres -d property_db

# Book DB
docker exec -it real-estate-book-db psql -U postgres -d book_db
```

## Sample API Calls

### 1. Register a User
```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "username": "testuser",
    "email": "test@example.com",
    "password": "password123"
  }'
```

### 2. Login
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "username": "testuser",
    "password": "password123"
  }'
```

### 3. Get Properties (with JWT token)
```bash
curl -X GET http://localhost:8080/api/properties \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

## Monitoring & Debugging

### View Logs
```bash
# All services
docker-compose logs -f

# Specific service
docker-compose logs -f auth-service
docker-compose logs -f customer-service
```

### Check Service Health
```bash
# Health endpoints
curl http://localhost:8084/actuator/health  # Auth Service
curl http://localhost:8085/actuator/health  # Customer Service
curl http://localhost:8082/actuator/health  # Agent Service
curl http://localhost:8081/actuator/health  # Property Service
curl http://localhost:8083/actuator/health  # Book Service
curl http://localhost:8080/actuator/health  # API Gateway
```

### Eureka Dashboard
Visit http://localhost:8761 to see all registered services.

## Stopping Services

```bash
# Stop all services
docker-compose down

# Stop and remove volumes (deletes all data)
docker-compose down -v

# Clean up everything
docker-compose down -v --remove-orphans
docker system prune -f --volumes
```

## Troubleshooting

### Common Issues

1. **Services not starting**: Check if ports are available
   ```bash
   netstat -an | findstr "8080\|8081\|8082\|8083\|8084\|8085\|8761"
   ```

2. **Database connection issues**: Ensure databases are running
   ```bash
   docker-compose ps | grep db
   ```

3. **Service discovery issues**: Check Eureka dashboard at http://localhost:8761

4. **Build failures**: Clean and rebuild
   ```bash
   .\mvnw.cmd clean install -DskipTests
   ```

### Development Mode

For development, you can run individual services locally while keeping databases in Docker:

1. Start only databases and infrastructure:
   ```bash
   docker-compose up -d auth-db customer-db agent-db property-db book-db redis adminer eureka-server
   ```

2. Run services locally with `dev` profile:
   ```bash
   .\mvnw.cmd spring-boot:run -Dspring-boot.run.profiles=dev
   ```

## Features

- **Service Discovery**: Automatic service registration with Eureka
- **Load Balancing**: Built-in load balancing via Spring Cloud Gateway
- **Authentication**: JWT-based authentication through API Gateway
- **Caching**: Redis caching for Property Service
- **Database**: PostgreSQL with separate databases per service
- **Health Checks**: All services expose health endpoints
- **Monitoring**: Actuator endpoints for metrics and monitoring
- **CORS**: Configured for cross-origin requests
- **Inter-Service Communication**: Feign clients for service-to-service calls

## Data Model

Each service has its own database with the following main entities:

- **Auth Service**: Users, Refresh Tokens
- **Customer Service**: Customers, Customer Preferences
- **Agent Service**: Agents, Agent Reviews
- **Property Service**: Properties, Property Images
- **Book Service**: Bookings, Booking Attendees, Booking History