# Property Service

A microservice for managing property listings in the Real Estate Property Management System.

## Features

### Core Functionality
- ✅ Complete CRUD operations for properties
- ✅ Advanced property search with multiple filters
- ✅ Pagination and sorting support
- ✅ Property status management (Available, Sold, Rented)
- ✅ Featured properties listing
- ✅ Property analytics (view count, favorites)

### Entity Model
The `Property` entity includes comprehensive fields:
- **Basic Info**: title, description, property type
- **Specifications**: bedrooms, bathrooms, area, furnishing status
- **Pricing**: price (supports both sale and rental)
- **Location**: address, city, state, zipCode, latitude, longitude
- **Media**: images (List)
- **Amenities**: amenities (List) - gym, pool, parking, etc.
- **Status**: available, featured, property status
- **Analytics**: viewCount, favoriteCount
- **Ownership**: ownerId (references Customer Service)
- **Audit**: createdAt, updatedAt (auto-managed)

### API Endpoints

#### Property Management
- `POST /api/properties` - Create new property (with validation)
- `GET /api/properties` - Get all properties (paginated)
- `GET /api/properties/{id}` - Get property by ID
- `PUT /api/properties/{id}` - Update property
- `DELETE /api/properties/{id}` - Delete property
- `PATCH /api/properties/{id}` - Partial update

#### Property Search & Filtering
- `POST /api/properties/search` - Advanced search with filters:
  - Property type (HOUSE, APARTMENT, VILLA, COMMERCIAL, LAND)
  - Price range (min/max)
  - Bedrooms/Bathrooms count
  - Location (city, state)
  - Area range
  - Furnishing status
  - Property status
  - Amenities filter

#### Property Discovery
- `GET /api/properties/available` - Get available properties
- `GET /api/properties/featured` - Get featured properties
- `GET /api/properties/recent` - Get recently added properties
- `GET /api/properties/city/{city}` - Get properties by city
- `GET /api/properties/owner/{ownerId}` - Get properties by owner

#### Property Status Management
- `PUT /api/properties/{id}/publish` - Publish property (make visible)
- `PUT /api/properties/{id}/sold` - Mark property as sold
- `PUT /api/properties/{id}/rented` - Mark property as rented
- `PUT /api/properties/{id}/status` - Update property status

#### Analytics
- `PUT /api/properties/{id}/view` - Increment view count

## Technology Stack

- **Framework**: Spring Boot 3.5.7
- **Language**: Java 17
- **Build Tool**: Maven
- **Database**: 
  - Development: H2 (in-memory)
  - Production: PostgreSQL
- **Service Discovery**: Eureka Client
- **Inter-Service Communication**: OpenFeign
- **Validation**: Jakarta Validation
- **Code Generation**: Lombok

## Architecture

```
┌─────────────────┐
│   Controller    │ - REST endpoints, DTOs, validation
└────────┬────────┘
         │
┌────────▼────────┐
│    Service      │ - Business logic, Feign client integration
└────────┬────────┘
         │
┌────────▼────────┐
│   Repository    │ - JPA queries, specifications
└────────┬────────┘
         │
┌────────▼────────┐
│    Entity       │ - Property domain model
└─────────────────┘
```

### Layer Responsibilities

1. **Controller Layer** (`PropertyController`)
   - Handles HTTP requests/responses
   - Uses DTOs for request/response
   - Input validation with `@Valid`
   - 17 REST endpoints

2. **Service Layer** (`PropertyService` interface, `PropertyServiceImpl`)
   - Business logic implementation
   - Feign client integration for owner validation
   - Exception handling
   - DTO ↔ Entity conversion

3. **Repository Layer** (`PropertyRepository`)
   - Data access with Spring Data JPA
   - Custom JPQL queries for advanced search
   - JpaSpecificationExecutor for dynamic queries

4. **Exception Handling**
   - `GlobalExceptionHandler` with `@RestControllerAdvice`
   - Custom exceptions: `PropertyNotFoundException`, `OwnerNotFoundException`
   - Standardized error responses

## Configuration

### Profiles

- **dev** (default): Uses H2 in-memory database
- **prod**: Uses PostgreSQL database

### Application Configuration

```yaml
# Development (application-dev.yml)
server:
  port: 8081
spring:
  datasource:
    url: jdbc:h2:mem:propertydb
    driver-class-name: org.h2.Driver
  jpa:
    hibernate:
      ddl-auto: create-drop
    show-sql: true
  h2:
    console:
      enabled: true
      path: /h2-console

# Production (application-prod.yml)
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/propertydb
    username: ${DB_USERNAME}
    password: ${DB_PASSWORD}
  jpa:
    hibernate:
      ddl-auto: update
    show-sql: false
```

### Service Discovery

```yaml
eureka:
  client:
    serviceUrl:
      defaultZone: http://localhost:8761/eureka/
  instance:
    preferIpAddress: true
```

## Running the Application

### Development Mode (H2)

```bash
# Using Maven wrapper
./mvnw spring-boot:run

# Or activate dev profile explicitly
./mvnw spring-boot:run -Dspring-boot.run.profiles=dev

# Run the application
./mvnw spring-boot:run
```

The service will start on **port 8081**.

## API Endpoints

### Base URL
```
http://localhost:8081/api/properties
```

### Endpoints

#### 1. Add Property
```http
POST /api/properties/add
Content-Type: application/json

{
  "title": "Luxury Villa",
  "description": "Beautiful 3BHK villa with garden",
  "location": "Mumbai",
  "price": 5000000.0,
  "propertyType": "Villa",
  "available": true,
  "ownerId": 101
}
```

#### 2. Get All Properties
```http
GET /api/properties/
```

#### 3. Get Property by ID
```http
GET /api/properties/{id}
```

#### 4. Get Properties by Location
```http
GET /api/properties/location/Mumbai
```

#### 5. Get Properties by Type
```http
GET /api/properties/type/Villa
```

## Property Types
- Apartment
- Villa
- Plot
- House
- Commercial
- PentHouse

## Project Structure
```
Property-Service/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/Property_Service/
│   │   │       ├── controller/
│   │   │       │   └── PropertyController.java
│   │   │       ├── entity/
│   │   │       │   └── Property.java
│   │   │       ├── repository/
│   │   │       │   └── PropertyRepository.java
│   │   │       ├── service/
│   │   │       │   └── PropertyService.java
│   │   │       └── PropertyServiceApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
├── Dockerfile
├── .dockerignore
├── pom.xml
└── README.md
```

## Eureka Integration
This service registers itself with Eureka Server. Ensure Eureka Server is running at:
```
http://localhost:8761
```

## Health Check
Once the application is running, verify it's registered with Eureka:
```
http://localhost:8761
```

## Testing with cURL

### Add a Property
```bash
curl -X POST http://localhost:8081/api/properties/add \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Luxury Villa",
    "description": "Beautiful 3BHK villa",
    "location": "Mumbai",
    "price": 5000000.0,
    "propertyType": "Villa",
    "available": true,
    "ownerId": 101
  }'
```

### Get All Properties
```bash
curl http://localhost:8081/api/properties/
```

## Future Enhancements
- [ ] JWT Authentication & Authorization
- [ ] Property image upload support
- [ ] Advanced search filters
- [ ] Property reviews and ratings
- [ ] Integration with Booking Service
- [ ] Integration with Agent Service
- [ ] Pagination and sorting
- [ ] API documentation with Swagger/OpenAPI

## Contributing
This is part of the Real Estate Property Management System microservices architecture.

## License
MIT License
