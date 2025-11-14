# Customer Service API Testing Guide

## 🚀 Application Status

✅ **Application started successfully on port 8080**  
✅ **PostgreSQL connected** (Database: customer_db)  
✅ **JWT Authentication enabled**  
✅ **All 30+ endpoints registered**

---

## 📋 Table of Contents

1. [Authentication Endpoints](#1-authentication-endpoints)
2. [Customer Registration & Profile](#2-customer-registration--profile)
3. [Search & Filter](#3-search--filter)
4. [Favorites Management](#4-favorites-management)
5. [Admin Operations](#5-admin-operations)
6. [Testing with Postman/cURL](#testing-examples)

---

## 1. Authentication Endpoints

### Register New Customer
**POST** `http://localhost:8080/api/customers/register`

```json
{
  "name": "John Doe",
  "email": "john.doe@example.com",
  "password": "SecurePass123!",
  "phone": "+1234567890"
}
```

**Response:**
```json
{
  "id": 1,
  "name": "John Doe",
  "email": "john.doe@example.com",
  "phone": "+1234567890",
  "customerType": "BUYER",
  "status": "ACTIVE",
  "createdAt": "2025-10-27T20:45:00"
}
```

---

### Login
**POST** `http://localhost:8080/api/auth/login`

```json
{
  "email": "john.doe@example.com",
  "password": "SecurePass123!"
}
```

**Response:**
```json
{
  "accessToken": "eyJhbGciOiJIUzI1NiJ9...",
  "refreshToken": "eyJhbGciOiJIUzI1NiJ9...",
  "tokenType": "Bearer",
  "expiresIn": 3600000,
  "customer": {
    "id": 1,
    "name": "John Doe",
    "email": "john.doe@example.com",
    "phone": "+1234567890",
    "customerType": "BUYER",
    "status": "ACTIVE"
  }
}
```

---

### Refresh Token
**POST** `http://localhost:8080/api/auth/refresh`

```json
{
  "refreshToken": "eyJhbGciOiJIUzI1NiJ9..."
}
```

---

### Logout
**POST** `http://localhost:8080/api/auth/logout`

**Headers:** `Authorization: Bearer <access_token>`

---

### Forgot Password
**POST** `http://localhost:8080/api/auth/forgot-password`

```json
{
  "email": "john.doe@example.com"
}
```

---

### Reset Password
**POST** `http://localhost:8080/api/auth/reset-password`

```json
{
  "resetToken": "reset-token-here",
  "newPassword": "NewSecurePass123!"
}
```

---

## 2. Customer Registration & Profile

### Get All Customers (Paginated)
**GET** `http://localhost:8080/api/customers?page=0&size=20&sortBy=id&sortDirection=ASC`

**Headers:** `Authorization: Bearer <access_token>`

**Response:**
```json
{
  "content": [
    {
      "id": 1,
      "name": "John Doe",
      "email": "john.doe@example.com",
      "phone": "+1234567890",
      "customerType": "BUYER",
      "status": "ACTIVE",
      "budgetMin": 100000.00,
      "budgetMax": 500000.00,
      "preferredLocations": ["New York", "Boston"],
      "propertyTypePreferences": ["APARTMENT", "HOUSE"],
      "createdAt": "2025-10-27T20:45:00"
    }
  ],
  "pageable": {
    "pageNumber": 0,
    "pageSize": 20
  },
  "totalElements": 1,
  "totalPages": 1
}
```

---

### Get Customer by ID
**GET** `http://localhost:8080/api/customers/1`

**Headers:** `Authorization: Bearer <access_token>`

---

### Get Current User Profile
**GET** `http://localhost:8080/api/customers/me`

**Headers:** `Authorization: Bearer <access_token>`

**Response:**
```json
{
  "id": 1,
  "name": "John Doe",
  "email": "john.doe@example.com",
  "phone": "+1234567890",
  "customerType": "BUYER",
  "status": "ACTIVE",
  "budgetMin": 100000.00,
  "budgetMax": 500000.00,
  "preferredLocations": ["New York", "Boston"],
  "propertyTypePreferences": ["APARTMENT", "HOUSE"],
  "contactPreference": "EMAIL",
  "kycVerified": false,
  "favoritePropertyIds": [],
  "viewingHistory": [],
  "createdAt": "2025-10-27T20:45:00",
  "lastLoginAt": "2025-10-27T21:00:00"
}
```

---

### Update Profile
**PUT** `http://localhost:8080/api/customers/1`

**Headers:** `Authorization: Bearer <access_token>`

```json
{
  "name": "John Doe Updated",
  "phone": "+1234567890",
  "customerType": "INVESTOR",
  "budgetMin": 200000.00,
  "budgetMax": 800000.00,
  "preferredLocations": ["Miami", "Los Angeles"],
  "propertyTypePreferences": ["VILLA", "COMMERCIAL"],
  "contactPreference": "PHONE",
  "address": "123 Main St",
  "city": "New York",
  "state": "NY",
  "zipCode": "10001",
  "country": "USA",
  "notes": "Interested in commercial properties"
}
```

---

### Update Current User Profile
**PUT** `http://localhost:8080/api/customers/me`

**Headers:** `Authorization: Bearer <access_token>`

```json
{
  "name": "John Doe Updated",
  "phone": "+1234567890",
  "budgetMin": 200000.00,
  "budgetMax": 800000.00,
  "preferredLocations": ["Miami", "Los Angeles"],
  "propertyTypePreferences": ["VILLA", "COMMERCIAL"]
}
```

---

### Delete Customer (Soft Delete)
**DELETE** `http://localhost:8080/api/customers/1`

**Headers:** `Authorization: Bearer <access_token>`

---

## 3. Search & Filter

### Search by Keyword (Combined Search)
**GET** `http://localhost:8080/api/customers/search?keyword=john&page=0&size=20`

**Headers:** `Authorization: Bearer <access_token>`

*Searches across name, email, and phone*

---

### Search by Name
**GET** `http://localhost:8080/api/customers/search/name?name=John`

**Headers:** `Authorization: Bearer <access_token>`

---

### Search by Email
**GET** `http://localhost:8080/api/customers/search/email?email=john.doe`

**Headers:** `Authorization: Bearer <access_token>`

---

### Search by Phone
**GET** `http://localhost:8080/api/customers/search/phone?phone=123456`

**Headers:** `Authorization: Bearer <access_token>`

---

### Filter by Customer Type and Status
**GET** `http://localhost:8080/api/customers/filter?customerType=BUYER&status=ACTIVE&page=0&size=20&sortBy=createdAt&sortDirection=DESC`

**Headers:** `Authorization: Bearer <access_token>`

**Query Parameters:**
- `customerType`: BUYER, SELLER, INVESTOR, AGENT, TENANT, LANDLORD
- `status`: ACTIVE, INACTIVE, BLOCKED, PENDING_VERIFICATION

---

## 4. Favorites Management

### Add Favorite Property
**POST** `http://localhost:8080/api/customers/1/favorites/101`

**Headers:** `Authorization: Bearer <access_token>`

**Response:** `200 OK`

---

### Remove Favorite Property
**DELETE** `http://localhost:8080/api/customers/1/favorites/101`

**Headers:** `Authorization: Bearer <access_token>`

---

### Get Favorite Properties
**GET** `http://localhost:8080/api/customers/1/favorites`

**Headers:** `Authorization: Bearer <access_token>`

**Response:**
```json
{
  "customerId": 1,
  "favoritePropertyIds": [101, 102, 103]
}
```

---

### Add Viewing History
**POST** `http://localhost:8080/api/customers/1/viewing-history/101`

**Headers:** `Authorization: Bearer <access_token>`

---

## 5. Admin Operations

### Change Password
**POST** `http://localhost:8080/api/customers/1/change-password`

**Headers:** `Authorization: Bearer <access_token>`

```json
{
  "currentPassword": "SecurePass123!",
  "newPassword": "NewSecurePass456!",
  "confirmPassword": "NewSecurePass456!"
}
```

---

### Change Current User Password
**POST** `http://localhost:8080/api/customers/me/change-password`

**Headers:** `Authorization: Bearer <access_token>`

```json
{
  "currentPassword": "SecurePass123!",
  "newPassword": "NewSecurePass456!",
  "confirmPassword": "NewSecurePass456!"
}
```

---

### Activate Customer Account
**POST** `http://localhost:8080/api/customers/1/activate`

**Headers:** `Authorization: Bearer <access_token>`

---

### Deactivate Customer Account
**POST** `http://localhost:8080/api/customers/1/deactivate`

**Headers:** `Authorization: Bearer <access_token>`

---

### Block Customer Account
**POST** `http://localhost:8080/api/customers/1/block`

**Headers:** `Authorization: Bearer <access_token>`

---

### Verify KYC
**POST** `http://localhost:8080/api/customers/1/verify-kyc`

**Headers:** `Authorization: Bearer <access_token>`

---

## Testing Examples

### Using cURL

#### 1. Register a Customer
```bash
curl -X POST http://localhost:8080/api/customers/register \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Jane Smith",
    "email": "jane.smith@example.com",
    "password": "SecurePass123!",
    "phone": "+9876543210"
  }'
```

#### 2. Login
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "jane.smith@example.com",
    "password": "SecurePass123!"
  }'
```

#### 3. Get Profile (with JWT token)
```bash
curl -X GET http://localhost:8080/api/customers/me \
  -H "Authorization: Bearer eyJhbGciOiJIUzI1NiJ9..."
```

#### 4. Update Profile
```bash
curl -X PUT http://localhost:8080/api/customers/me \
  -H "Authorization: Bearer eyJhbGciOiJIUzI1NiJ9..." \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Jane Smith Updated",
    "phone": "+9876543210",
    "budgetMin": 150000.00,
    "budgetMax": 600000.00,
    "preferredLocations": ["Chicago", "Seattle"],
    "propertyTypePreferences": ["APARTMENT", "VILLA"]
  }'
```

#### 5. Search Customers
```bash
curl -X GET "http://localhost:8080/api/customers/search?keyword=jane&page=0&size=10" \
  -H "Authorization: Bearer eyJhbGciOiJIUzI1NiJ9..."
```

#### 6. Filter Customers
```bash
curl -X GET "http://localhost:8080/api/customers/filter?customerType=BUYER&status=ACTIVE&page=0&size=10" \
  -H "Authorization: Bearer eyJhbGciOiJIUzI1NiJ9..."
```

#### 7. Add Favorite Property
```bash
curl -X POST http://localhost:8080/api/customers/1/favorites/101 \
  -H "Authorization: Bearer eyJhbGciOiJIUzI1NiJ9..."
```

#### 8. Get Favorites
```bash
curl -X GET http://localhost:8080/api/customers/1/favorites \
  -H "Authorization: Bearer eyJhbGciOiJIUzI1NiJ9..."
```

---

### Using PowerShell (Windows)

#### 1. Register
```powershell
$body = @{
    name = "Jane Smith"
    email = "jane.smith@example.com"
    password = "SecurePass123!"
    phone = "+9876543210"
} | ConvertTo-Json

Invoke-RestMethod -Uri "http://localhost:8080/api/customers/register" `
    -Method Post `
    -ContentType "application/json" `
    -Body $body
```

#### 2. Login
```powershell
$body = @{
    email = "jane.smith@example.com"
    password = "SecurePass123!"
} | ConvertTo-Json

$response = Invoke-RestMethod -Uri "http://localhost:8080/api/auth/login" `
    -Method Post `
    -ContentType "application/json" `
    -Body $body

$token = $response.accessToken
Write-Host "Access Token: $token"
```

#### 3. Get Profile
```powershell
Invoke-RestMethod -Uri "http://localhost:8080/api/customers/me" `
    -Method Get `
    -Headers @{ Authorization = "Bearer $token" }
```

---

## 🔐 Security Features

1. **JWT Authentication**
   - Access token expires in 1 hour
   - Refresh token expires in 24 hours
   - Tokens stored in memory (stateless sessions)

2. **Password Security**
   - BCrypt hashing (strength: 10)
   - Password validation in DTOs

3. **Account Security**
   - Failed login attempt tracking
   - Account locks after 5 failed attempts
   - Status validation (ACTIVE, INACTIVE, BLOCKED)

4. **Public Endpoints** (No authentication required)
   - `/api/customers/register`
   - `/api/auth/login`
   - `/api/auth/refresh`
   - `/api/auth/forgot-password`
   - `/api/auth/reset-password`

5. **Protected Endpoints** (Require Bearer token)
   - All other endpoints

---

## ⚠️ Known Issue

**Eureka Registration Failure**: The application tries to register with Eureka Server at `http://localhost:8761`, but since it's not running, you'll see connection warnings in the logs. This is **expected and not critical** for standalone operation.

**To disable Eureka** (optional), add to `application.yml`:
```yaml
eureka:
  client:
    enabled: false
```

---

## 📊 Database Schema

**Table:** `customers`

| Column | Type | Description |
|--------|------|-------------|
| id | BIGINT | Primary key |
| name | VARCHAR(255) | Customer name |
| email | VARCHAR(255) | Unique email |
| password | VARCHAR(255) | BCrypt hashed |
| phone | VARCHAR(20) | Contact number |
| customer_type | VARCHAR(50) | BUYER, SELLER, etc. |
| status | VARCHAR(50) | ACTIVE, INACTIVE, etc. |
| budget_min | DECIMAL(15,2) | Minimum budget |
| budget_max | DECIMAL(15,2) | Maximum budget |
| preferred_locations | TEXT | JSON array |
| property_type_preferences | TEXT | JSON array |
| contact_preference | VARCHAR(50) | EMAIL, PHONE, etc. |
| kyc_verified | BOOLEAN | KYC status |
| profile_picture | TEXT | URL/path |
| account_locked | BOOLEAN | Lock status |
| failed_login_attempts | INT | Failed attempts |
| favorite_property_ids | TEXT | JSON array |
| viewing_history | TEXT | JSON array |
| address, city, state, zip_code, country | VARCHAR | Location details |
| notes | TEXT | Additional notes |
| created_at | TIMESTAMP | Creation time |
| updated_at | TIMESTAMP | Last update |
| last_login_at | TIMESTAMP | Last login |

---

## 🚀 Next Steps

1. **Start the application**:
   ```powershell
   .\mvnw.cmd spring-boot:run
   ```

2. **Test registration** using Postman or cURL

3. **Login** to get JWT token

4. **Test protected endpoints** with Bearer token

5. **Optional**: Set up Eureka Server for service discovery

---

## 📝 Notes

- Default port: **8080**
- Database: **PostgreSQL** on `localhost:5432`
- Database name: **customer_db**
- JWT secret configured (change in production!)
- All timestamps in ISO-8601 format
- Pagination defaults: page=0, size=20
- Soft delete: Sets status to INACTIVE

---

## 📧 Support

For issues or questions about the Customer Service API, refer to:
- Application logs: Console output
- Database: PostgreSQL customer_db
- JWT tokens: Check expiration times (1hr access, 24hr refresh)
