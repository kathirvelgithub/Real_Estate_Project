# Quick Start Guide - Real Estate Microservices Docker

## 🚀 Start All Services
```powershell
# Option 1: Using the startup script
.\docker-startup.ps1

# Option 2: Manual start
docker-compose up -d

# Option 3: Start infrastructure first, then services
docker-compose up -d auth-db customer-db agent-db property-db book-db redis adminer
docker-compose up -d eureka-server
docker-compose up -d auth-service customer-service agent-service property-service book-service api-gateway
```

## 📋 Service URLs (Once Running)
- **Eureka Dashboard**: http://localhost:8761
- **API Gateway**: http://localhost:8080
- **Database Admin**: http://localhost:8090
- **Individual Services**: 
  - Auth: http://localhost:8084
  - Customer: http://localhost:8085  
  - Agent: http://localhost:8082
  - Property: http://localhost:8081
  - Book: http://localhost:8083

## 🔧 Troubleshooting
```powershell
# Check status
docker-compose ps

# View logs
docker-compose logs -f [service-name]

# Restart a service
docker-compose restart [service-name]

# Stop all
docker-compose down

# Clean restart
docker-compose down -v
docker-compose up -d
```

## 🧪 Test the API
```bash
# Register user
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{"username": "test", "email": "test@test.com", "password": "password"}'

# Login and get JWT
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username": "test", "password": "password"}'

# Use JWT to access protected endpoints
curl -X GET http://localhost:8080/api/properties \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

## 📊 Database Access
- **Adminer**: http://localhost:8090
- **Servers**: auth-db:5432, customer-db:5433, agent-db:5434, property-db:5435, book-db:5436
- **Credentials**: postgres/password

## ✨ Features Implemented
✅ Service Discovery (Eureka)
✅ API Gateway with JWT Authentication
✅ Inter-service communication (Feign)
✅ Database per service pattern
✅ Redis caching
✅ Health checks
✅ Docker networking
✅ Sample data pre-loaded