# Quick Start Guide - Property Service

## 🚀 Running the Application in 3 Steps

### Step 1: Start Eureka Server
Make sure your Eureka Server is running on port 8761 first.

### Step 2: Run Property Service

#### Option A: Development Mode (H2 Database - Recommended for Testing)
```bash
# Navigate to project directory
cd Property-Service

# Run with Maven wrapper (Windows)
.\mvnw.cmd spring-boot:run

# Or on Linux/Mac
./mvnw spring-boot:run

```bash
./mvnw.cmd spring-boot:run
```

Or run the JAR file:
```bash
java -jar target/Property-Service-0.0.1-SNAPSHOT.jar
```

### Step 5: Verify the Service is Running

The service should start on **http://localhost:8081**

Check if it's registered with Eureka (if Eureka server is running):
**http://localhost:8761**

---

## 📝 Testing the API

### Using cURL

#### 1. Add a Property
```bash
curl -X POST http://localhost:8081/api/properties/add -H "Content-Type: application/json" -d "{\"title\":\"Luxury Villa\",\"description\":\"Beautiful 4BHK villa with pool\",\"location\":\"Mumbai\",\"price\":25000000,\"propertyType\":\"Villa\",\"available\":true,\"ownerId\":101}"
```

#### 2. Get All Properties
```bash
curl http://localhost:8081/api/properties/
```

#### 3. Get Property by ID
```bash
curl http://localhost:8081/api/properties/1
```

#### 4. Search by Location
```bash
curl http://localhost:8081/api/properties/location/Mumbai
```

#### 5. Search by Type
```bash
curl http://localhost:8081/api/properties/type/Villa
```

### Using PowerShell

#### Add a Property
```powershell
$body = @{
    title = "Luxury Villa"
    description = "Beautiful 4BHK villa with pool"
    location = "Mumbai"
    price = 25000000
    propertyType = "Villa"
    available = $true
    ownerId = 101
} | ConvertTo-Json

Invoke-RestMethod -Uri "http://localhost:8081/api/properties/add" -Method Post -Body $body -ContentType "application/json"
```

#### Get All Properties
```powershell
Invoke-RestMethod -Uri "http://localhost:8081/api/properties/" -Method Get
```

---

##  Troubleshooting

### Port Already in Use
If port 8081 is already in use, change it in `application.properties`:
```properties
server.port=8082
```

### Database Connection Issues
- Ensure PostgreSQL is running
- Check database credentials
- Verify the database name exists

### Eureka Registration Issues
- Make sure Eureka Server is running on port 8761
- Check the Eureka URL in application.properties

---

## 📊 Sample Data

To insert sample data, connect to your PostgreSQL database and run:
```bash
psql -U postgres -d property_db -f src/main/resources/sample-data.sql
```

Or use any PostgreSQL client to execute the SQL file.

---

## ✅ Next Steps

1. ✅ Property Service is running
2. 🔜 Set up Eureka Server (if not already running)
3. 🔜 Create Agent Service
4. 🔜 Create Customer Service
5. 🔜 Create Booking Service
6. 🔜 Set up API Gateway
7. 🔜 Add JWT Authentication

---

## 📞 Support

For issues or questions, refer to the main README.md file.
