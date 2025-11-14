# Property Service API Testing Guide

Base URL: `http://localhost:8081`

---

## 1. Create Property
**POST** `/api/properties`

### Request Body:
```json
{
  "title": "Luxury Villa in Downtown",
  "description": "Spacious 4BHK villa with modern amenities, swimming pool, and garden",
  "location": "Chennai Downtown",
  "price": 15000000.00,
  "propertyType": "VILLA",
  "bedrooms": 4,
  "bathrooms": 3,
  "area": 3500.00,
  "furnishingStatus": "FULLY_FURNISHED",
  "propertyStatus": "AVAILABLE",
  "available": true,
  "featured": true,
  "address": "123 Main Street",
  "city": "Chennai",
  "state": "Tamil Nadu",
  "zipCode": "600001",
  "latitude": 13.0827,
  "longitude": 80.2707,
  "ownerId": 1,
  "amenities": ["Swimming Pool", "Gym", "Garden", "Security"],
  "images": ["villa1.jpg", "villa2.jpg", "villa3.jpg"]
}
```

### cURL Command:
```bash
curl -X POST http://localhost:8081/api/properties \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Luxury Villa in Downtown",
    "description": "Spacious 4BHK villa with modern amenities",
    "location": "Chennai Downtown",
    "price": 15000000.00,
    "propertyType": "VILLA",
    "bedrooms": 4,
    "bathrooms": 3,
    "area": 3500.00,
    "furnishingStatus": "FULLY_FURNISHED",
    "propertyStatus": "AVAILABLE",
    "available": true,
    "featured": true,
    "address": "123 Main Street",
    "city": "Chennai",
    "state": "Tamil Nadu",
    "zipCode": "600001",
    "latitude": 13.0827,
    "longitude": 80.2707,
    "ownerId": 1,
    "amenities": ["Swimming Pool", "Gym", "Garden"],
    "images": ["villa1.jpg", "villa2.jpg"]
  }'
```

---

## 2. Get All Properties (Paginated)
**GET** `/api/properties?page=0&size=10&sort=createdAt,desc`

### cURL Command:
```bash
curl -X GET "http://localhost:8081/api/properties?page=0&size=10&sort=createdAt,desc"
```

### Response Example:
```json
{
  "content": [
    {
      "id": 1,
      "title": "Luxury Villa in Downtown",
      "description": "Spacious 4BHK villa",
      "price": 15000000.00,
      "available": true
    }
  ],
  "pageable": {
    "pageNumber": 0,
    "pageSize": 10
  },
  "totalElements": 1,
  "totalPages": 1
}
```

---

## 3. Get Property by ID
**GET** `/api/properties/{id}`

### cURL Command:
```bash
curl -X GET http://localhost:8081/api/properties/1
```

---

## 4. Update Property (Full Update)
**PUT** `/api/properties/{id}`

### Request Body:
```json
{
  "title": "Updated Luxury Villa",
  "description": "Recently renovated 4BHK villa with premium features",
  "location": "Chennai Downtown - Prime Location",
  "price": 17500000.00,
  "propertyType": "VILLA",
  "bedrooms": 4,
  "bathrooms": 4,
  "area": 4000.00,
  "furnishingStatus": "FULLY_FURNISHED",
  "propertyStatus": "AVAILABLE",
  "available": true,
  "featured": true,
  "address": "123 Main Street",
  "city": "Chennai",
  "state": "Tamil Nadu",
  "zipCode": "600001",
  "latitude": 13.0827,
  "longitude": 80.2707,
  "ownerId": 1,
  "amenities": ["Swimming Pool", "Gym", "Garden", "Security", "Home Theater"],
  "images": ["villa1.jpg", "villa2.jpg", "villa3.jpg", "villa4.jpg"]
}
```

### cURL Command:
```bash
curl -X PUT http://localhost:8081/api/properties/1 \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Updated Luxury Villa",
    "description": "Recently renovated 4BHK villa",
    "location": "Chennai Downtown",
    "price": 17500000.00,
    "propertyType": "VILLA",
    "bedrooms": 4,
    "bathrooms": 4,
    "area": 4000.00,
    "furnishingStatus": "FULLY_FURNISHED",
    "propertyStatus": "AVAILABLE",
    "available": true,
    "featured": true,
    "address": "123 Main Street",
    "city": "Chennai",
    "state": "Tamil Nadu",
    "zipCode": "600001",
    "latitude": 13.0827,
    "longitude": 80.2707,
    "ownerId": 1,
    "amenities": ["Swimming Pool", "Gym", "Garden", "Security"],
    "images": ["villa1.jpg", "villa2.jpg", "villa3.jpg"]
  }'
```

---

## 5. Partial Update Property
**PATCH** `/api/properties/{id}`

### Request Body (Update only price and status):
```json
{
  "price": 16000000.00,
  "propertyStatus": "UNDER_NEGOTIATION"
}
```

### cURL Command:
```bash
curl -X PATCH http://localhost:8081/api/properties/1 \
  -H "Content-Type: application/json" \
  -d '{
    "price": 16000000.00,
    "propertyStatus": "UNDER_NEGOTIATION"
  }'
```

---

## 6. Delete Property
**DELETE** `/api/properties/{id}`

### cURL Command:
```bash
curl -X DELETE http://localhost:8081/api/properties/1
```

---

## 7. Advanced Search
**POST** `/api/properties/search?page=0&size=10`

### Request Body (All filters):
```json
{
  "propertyType": "APARTMENT",
  "city": "Chennai",
  "state": "Tamil Nadu",
  "minPrice": 5000000.00,
  "maxPrice": 15000000.00,
  "minBedrooms": 2,
  "maxBedrooms": 3,
  "minArea": 1000.00,
  "maxArea": 2000.00,
  "furnishingStatus": "SEMI_FURNISHED"
}
```

### Request Body (Minimal filters):
```json
{
  "city": "Chennai",
  "minPrice": 5000000.00,
  "maxPrice": 20000000.00
}
```

### cURL Command:
```bash
curl -X POST "http://localhost:8081/api/properties/search?page=0&size=10" \
  -H "Content-Type: application/json" \
  -d '{
    "city": "Chennai",
    "minPrice": 5000000.00,
    "maxPrice": 20000000.00,
    "minBedrooms": 2
  }'
```

---

## 8. Get Available Properties
**GET** `/api/properties/available?page=0&size=10`

### cURL Command:
```bash
curl -X GET "http://localhost:8081/api/properties/available?page=0&size=10"
```

---

## 9. Get Featured Properties
**GET** `/api/properties/featured`

### cURL Command:
```bash
curl -X GET http://localhost:8081/api/properties/featured
```

---

## 10. Get Recent Properties
**GET** `/api/properties/recent`

### cURL Command:
```bash
curl -X GET http://localhost:8081/api/properties/recent
```

---

## 11. Get Properties by City
**GET** `/api/properties/city/{city}`

### cURL Command:
```bash
curl -X GET http://localhost:8081/api/properties/city/Chennai
```

---

## 12. Get Properties by Owner
**GET** `/api/properties/owner/{ownerId}`

### cURL Command:
```bash
curl -X GET http://localhost:8081/api/properties/owner/1
```

---

## 13. Publish Property
**PUT** `/api/properties/{id}/publish`

### cURL Command:
```bash
curl -X PUT http://localhost:8081/api/properties/1/publish
```

---

## 14. Mark Property as Sold
**PUT** `/api/properties/{id}/sold`

### cURL Command:
```bash
curl -X PUT http://localhost:8081/api/properties/1/sold
```

---

## 15. Mark Property as Rented
**PUT** `/api/properties/{id}/rented`

### cURL Command:
```bash
curl -X PUT http://localhost:8081/api/properties/1/rented
```

---

## 16. Update Property Status
**PUT** `/api/properties/{id}/status?status=UNDER_OFFER`

### cURL Command:
```bash
curl -X PUT "http://localhost:8081/api/properties/1/status?status=UNDER_OFFER"
```

### Available Status Values:
- `AVAILABLE`
- `UNDER_NEGOTIATION`
- `UNDER_OFFER`
- `SOLD`
- `RENTED`
- `OFF_MARKET`

---

## 17. Increment View Count
**PUT** `/api/properties/{id}/view`

### cURL Command:
```bash
curl -X PUT http://localhost:8081/api/properties/1/view
```

---

## Sample Test Data

### Test Case 1: Apartment
```json
{
  "title": "Modern 2BHK Apartment",
  "description": "Newly built apartment in IT corridor",
  "location": "OMR Road, Chennai",
  "price": 7500000.00,
  "propertyType": "APARTMENT",
  "bedrooms": 2,
  "bathrooms": 2,
  "area": 1200.00,
  "furnishingStatus": "SEMI_FURNISHED",
  "propertyStatus": "AVAILABLE",
  "available": true,
  "featured": false,
  "address": "45 OMR Road",
  "city": "Chennai",
  "state": "Tamil Nadu",
  "zipCode": "600096",
  "latitude": 12.9141,
  "longitude": 80.2278,
  "ownerId": 2,
  "amenities": ["Parking", "Lift", "Security"],
  "images": ["apt1.jpg", "apt2.jpg"]
}
```

### Test Case 2: Commercial Property
```json
{
  "title": "Commercial Office Space",
  "description": "Prime office space in business district",
  "location": "Mount Road, Chennai",
  "price": 25000000.00,
  "propertyType": "COMMERCIAL",
  "bedrooms": 0,
  "bathrooms": 2,
  "area": 5000.00,
  "furnishingStatus": "UNFURNISHED",
  "propertyStatus": "AVAILABLE",
  "available": true,
  "featured": true,
  "address": "12 Mount Road",
  "city": "Chennai",
  "state": "Tamil Nadu",
  "zipCode": "600002",
  "latitude": 13.0569,
  "longitude": 80.2506,
  "ownerId": 3,
  "amenities": ["Central AC", "Parking", "Conference Room"],
  "images": ["office1.jpg", "office2.jpg", "office3.jpg"]
}
```

### Test Case 3: Budget Property
```json
{
  "title": "Affordable 1BHK Studio",
  "description": "Perfect for students and professionals",
  "location": "Velachery, Chennai",
  "price": 3500000.00,
  "propertyType": "APARTMENT",
  "bedrooms": 1,
  "bathrooms": 1,
  "area": 450.00,
  "furnishingStatus": "SEMI_FURNISHED",
  "propertyStatus": "AVAILABLE",
  "available": true,
  "featured": false,
  "address": "89 Velachery Road",
  "city": "Chennai",
  "state": "Tamil Nadu",
  "zipCode": "600042",
  "latitude": 12.9750,
  "longitude": 80.2212,
  "ownerId": 2,
  "amenities": ["Parking"],
  "images": ["studio1.jpg"]
}
```

---

## Testing with PowerShell

### Using Invoke-RestMethod (PowerShell)

#### Create Property:
```powershell
$body = @{
    title = "Test Property"
    description = "Test Description"
    location = "Test Location"
    price = 5000000.00
    propertyType = "APARTMENT"
    bedrooms = 2
    bathrooms = 2
    area = 1000.00
    furnishingStatus = "SEMI_FURNISHED"
    propertyStatus = "AVAILABLE"
    available = $true
    featured = $false
    address = "Test Address"
    city = "Chennai"
    state = "Tamil Nadu"
    zipCode = "600001"
    latitude = 13.0827
    longitude = 80.2707
    ownerId = 1
    amenities = @("Parking", "Lift")
    images = @("test.jpg")
} | ConvertTo-Json

Invoke-RestMethod -Uri "http://localhost:8081/api/properties" `
    -Method Post `
    -Body $body `
    -ContentType "application/json"
```

#### Get All Properties:
```powershell
Invoke-RestMethod -Uri "http://localhost:8081/api/properties?page=0&size=10" -Method Get
```

#### Get Property by ID:
```powershell
Invoke-RestMethod -Uri "http://localhost:8081/api/properties/1" -Method Get
```

#### Delete Property:
```powershell
Invoke-RestMethod -Uri "http://localhost:8081/api/properties/1" -Method Delete
```

---

## Validation Rules

### Required Fields:
- `title` (5-100 characters)
- `location` (not blank)
- `price` (must be positive)
- `propertyType` (not blank)
- `ownerId` (not null)

### Optional Fields:
- `description` (max 2000 characters)
- `bedrooms` (0-20)
- `bathrooms` (0-20)
- `area` (must be positive if provided)
- `amenities` (list)
- `images` (list)
- All other fields

### Validation Error Response:
```json
{
  "timestamp": "2025-10-27T23:45:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Validation failed",
  "errors": {
    "title": "Title is required",
    "price": "Price must be positive"
  }
}
```

---

## Testing Sequence

1. **Create** 3-4 properties with different data
2. **Get All** properties - verify pagination
3. **Search** properties by city/price range
4. **Get by ID** - verify single property details
5. **Update** a property - change price
6. **Partial Update** - change only status
7. **Mark as Sold** - test status change
8. **Increment View** - test analytics
9. **Get Featured** - verify featured properties
10. **Get by Owner** - verify owner filter
11. **Delete** - remove a property

---

## Expected HTTP Status Codes

- `200 OK` - Successful GET, PUT, PATCH
- `201 Created` - Successful POST
- `204 No Content` - Successful DELETE
- `400 Bad Request` - Validation errors
- `404 Not Found` - Property not found
- `500 Internal Server Error` - Server error

---

## Notes

- Replace `{id}` with actual property ID in URLs
- All prices are in Indian Rupees (₹)
- Area is in square feet
- Coordinates are for Chennai, Tamil Nadu
- Adjust `ownerId` based on Customer-Service data
