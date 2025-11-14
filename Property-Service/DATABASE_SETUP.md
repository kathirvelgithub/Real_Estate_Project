# Database Setup Guide

## PostgreSQL Connection Status ✅

**Good News!** Your Property-Service application is successfully connecting to PostgreSQL. The connection test shows:
- ✅ PostgreSQL driver loaded correctly
- ✅ Connection parameters are correct (localhost:5432)
- ✅ Username/password authentication working (postgres/root)
- ❌ Database `property_db` does not exist yet (needs to be created)

## How to Create the Database

### Option 1: Using pgAdmin (Recommended)
1. Open **pgAdmin**
2. Connect to your PostgreSQL server (localhost)
3. Right-click on **Databases** → **Create** → **Database**
4. Enter database name: `property_db`
5. Click **Save**

### Option 2: Using Command Line (if psql is in PATH)
```bash
psql -U postgres -c "CREATE DATABASE property_db;"
```

### Option 3: Using any SQL Client
Run this SQL command:
```sql
CREATE DATABASE property_db;
```

## Verify Connection

After creating the database, run the application again:

```powershell
.\mvnw.cmd spring-boot:run "-Dspring-boot.run.arguments=--spring.profiles.active=prod"
```

## Database Configuration

### Production Profile (application-prod.yml)
```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/property_db
    username: postgres
    password: root
    driver-class-name: org.postgresql.Driver
  
  jpa:
    hibernate:
      ddl-auto: update  # Will auto-create tables
```

### Development Profile (application-dev.yml)
```yaml
spring:
  datasource:
    url: jdbc:h2:mem:propertydb  # In-memory database
    driver-class-name: org.h2.Driver
  
  h2:
    console:
      enabled: true  # Access at http://localhost:8081/h2-console
```

## Tables That Will Be Auto-Created

When you run the application after creating `property_db`, Hibernate will automatically create:

1. **property** - Main property table with columns:
   - id (bigint, primary key)
   - title, description, property_type
   - price, bedrooms, bathrooms, area
   - address, city, state, zip_code
   - latitude, longitude
   - status, furnishing_status
   - is_available, is_featured
   - owner_id (foreign key to customer service)
   - view_count, favorite_count
   - created_at, updated_at

2. **property_amenities** - Join table for amenities list

3. **property_images** - Join table for image URLs

## Next Steps

1. ✅ Create the `property_db` database using one of the methods above
2. ✅ Run the application with production profile
3. ✅ Verify tables are created automatically
4. ✅ Test the REST API endpoints
5. ✅ Load sample data (optional)

## Testing the Application

Once the database is created and application starts successfully:

### Check Application Health
```
GET http://localhost:8081/actuator/health
```

### Test Property Endpoints
```
GET http://localhost:8081/api/properties
POST http://localhost:8081/api/properties
GET http://localhost:8081/api/properties/{id}
```

## Connection Troubleshooting

### If you see "database does not exist"
- Create the database as shown above

### If you see "password authentication failed"
- Update password in `application-prod.yml`

### If you see "connection refused"
- Ensure PostgreSQL is running
- Check port 5432 is not blocked
- Verify PostgreSQL service is started

## Profile Selection

### Run with Development Profile (H2)
```powershell
.\mvnw.cmd spring-boot:run
# or
.\mvnw.cmd spring-boot:run "-Dspring-boot.run.arguments=--spring.profiles.active=dev"
```

### Run with Production Profile (PostgreSQL)
```powershell
.\mvnw.cmd spring-boot:run "-Dspring-boot.run.arguments=--spring.profiles.active=prod"
```

## Database User (Optional - Production)

For production deployments, create a dedicated database user:

```sql
CREATE USER property_user WITH PASSWORD 'your_secure_password';
GRANT ALL PRIVILEGES ON DATABASE property_db TO property_user;
GRANT ALL PRIVILEGES ON ALL TABLES IN SCHEMA public TO property_user;
GRANT ALL PRIVILEGES ON ALL SEQUENCES IN SCHEMA public TO property_user;
```

Then update `application-prod.yml`:
```yaml
spring:
  datasource:
    username: property_user
    password: your_secure_password
```
