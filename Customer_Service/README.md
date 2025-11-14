# Customer Service - Real Estate Management System

A Spring Boot 3 microservice for managing customers in a real estate property management system.

## Tech Stack

- **Java**: 21
- **Spring Boot**: 3.5.7
- **Spring Cloud**: 2025.0.0
- **Database**: PostgreSQL (production) / H2 (dev profile)
- **Security**: BCrypt password encoding
- **Build Tool**: Maven
- **Service Discovery**: Eureka Client (ready for registration)

## Features

- ✅ Customer registration with email validation
- ✅ Retrieve all customers
- ✅ Retrieve customer by ID
- ✅ Password encryption (BCrypt)
- ✅ Input validation using Jakarta Validation
- ✅ Eureka client configuration (auto-registers when Eureka server is available)
- ✅ H2 in-memory database for local development
- ✅ PostgreSQL configuration for production

## Project Structure

```
src/main/java/com/example/Customer_Service/
├── CustomerServiceApplication.java    # Main application entry point
├── controller/
│   └── CustomerController.java        # REST endpoints
├── dto/
│   ├── CustomerRegisterRequest.java   # Registration request DTO
│   └── CustomerResponse.java          # Customer response DTO (no password)
├── model/
│   └── Customer.java                  # JPA entity
├── repository/
│   └── CustomerRepository.java        # Spring Data JPA repository
└── service/
    ├── CustomerService.java           # Service interface
    └── CustomerServiceImpl.java       # Service implementation
```

## API Endpoints

### 1. Register a New Customer
**POST** `/api/customers/register`

**Request Body:**
```json
{
  "name": "John Doe",
  "email": "john.doe@example.com",
  "phone": "1234567890",
  "password": "securePassword123"
}
```

**Response:** `201 Created`
```json
{
  "id": 1,
  "name": "John Doe",
  "email": "john.doe@example.com",
  "phone": "1234567890"
}
```

### 2. Get All Customers
**GET** `/api/customers`

**Response:** `200 OK`
```json
[
  {
    "id": 1,
    "name": "John Doe",
    "email": "john.doe@example.com",
    "phone": "1234567890"
  }
]
```

### 3. Get Customer by ID
**GET** `/api/customers/{id}`

**Response:** `200 OK`
```json
{
  "id": 1,
  "name": "John Doe",
  "email": "john.doe@example.com",
  "phone": "1234567890"
}
```

**Error Response:** `404 Not Found` if customer doesn't exist

## Running the Application

### Prerequisites
- Java 21 (JDK)
- Maven (or use included Maven Wrapper)

### Option 1: Development Mode (H2 In-Memory Database)
```powershell
# Set JAVA_HOME to JDK 21
$env:JAVA_HOME = "C:\Program Files\Java\jdk-21"

# Run with dev profile
.\mvnw.cmd spring-boot:run "-Dspring-boot.run.profiles=dev"
```

The application will start on **http://localhost:8080**

### Option 2: Production Mode (PostgreSQL)
1. Ensure PostgreSQL is running
2. Create database: `customer_db`
3. Set environment variables or update `application.yml`:
   - `SPRING_DATASOURCE_URL`
   - `SPRING_DATASOURCE_USERNAME`
   - `SPRING_DATASOURCE_PASSWORD`
4. Run:
```powershell
$env:JAVA_HOME = "C:\Program Files\Java\jdk-21"
.\mvnw.cmd spring-boot:run
```

### Building the Project
```powershell
$env:JAVA_HOME = "C:\Program Files\Java\jdk-21"
.\mvnw.cmd clean package
```

The executable JAR will be in `target/Customer_Service-0.0.1-SNAPSHOT.jar`

## Testing the API

### Using PowerShell (Invoke-RestMethod)

#### Register a customer:
```powershell
$body = @{
    name = "Alice Johnson"
    email = "alice@example.com"
    phone = "9876543210"
    password = "mySecret123"
} | ConvertTo-Json

Invoke-RestMethod -Uri "http://localhost:8080/api/customers/register" -Method POST -Body $body -ContentType "application/json"
```

#### Get all customers:
```powershell
Invoke-RestMethod -Uri "http://localhost:8080/api/customers" -Method GET
```

#### Get customer by ID:
```powershell
Invoke-RestMethod -Uri "http://localhost:8080/api/customers/1" -Method GET
```

### Using curl

#### Register a customer:
```bash
curl -X POST http://localhost:8080/api/customers/register \
  -H "Content-Type: application/json" \
  -d '{"name":"Bob Smith","email":"bob@example.com","phone":"5551234567","password":"pass123"}'
```

#### Get all customers:
```bash
curl http://localhost:8080/api/customers
```

#### Get customer by ID:
```bash
curl http://localhost:8080/api/customers/1
```

## Configuration

### Database Configuration
Edit `src/main/resources/application.yml`:

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/customer_db
    username: postgres
    password: postgres
```

### Eureka Configuration
The service is configured to register with Eureka server at `http://localhost:8761/eureka`.
Update the `application.yml` if your Eureka server is at a different location:

```yaml
eureka:
  client:
    service-url:
      defaultZone: http://your-eureka-server:8761/eureka
```

**Note:** The service will run fine without Eureka server, but will log warnings about connection failures.

## Validation Rules

- **name**: Required, not blank
- **email**: Required, valid email format
- **phone**: Required, 5-30 characters
- **password**: Required, 6-100 characters (stored encrypted)

## Security Notes

- Passwords are encrypted using BCrypt before storing
- Password field is never returned in API responses
- Spring Security is included but endpoints are currently open (no authentication required)
- **TODO**: Add JWT authentication for production use

## Next Steps

1. **Add JWT Authentication**
   - Secure endpoints with JWT tokens
   - Implement login/authentication endpoints

2. **Add Eureka Server**
   - Set up a separate Eureka server microservice
   - Verify service registration

3. **Add API Gateway**
   - Implement Spring Cloud Gateway for routing
   - Centralize authentication at gateway level

4. **Add Integration Tests**
   - Use Testcontainers for PostgreSQL integration tests
   - Add controller and service layer tests

5. **Add Docker Support**
   - Create Dockerfile
   - Add docker-compose.yml for local orchestration

6. **Add Database Migrations**
   - Integrate Flyway or Liquibase
   - Version control database schema changes

7. **Add Inter-service Communication**
   - Implement OpenFeign clients for calling other services
   - Add Resilience4j for circuit breaking

## Troubleshooting

### Build fails with "release version 21 not supported"
- Ensure JAVA_HOME points to JDK 21
- Verify: `java -version` shows Java 21

### Application won't start - database connection error
- Use dev profile with H2: add `-Dspring-boot.run.profiles=dev`
- Or ensure PostgreSQL is running and credentials are correct

### Eureka connection warnings
- These are normal if Eureka server is not running
- The service will still work for local testing

## License

This is a demo project for educational purposes.
