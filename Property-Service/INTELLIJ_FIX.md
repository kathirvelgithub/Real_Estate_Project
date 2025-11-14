# Property-Service - Fix for IntelliJ Data.sql Issue

## Problem
When running in IntelliJ, you may see: `Table "PROPERTY" not found` error from `data.sql`

## Solution Applied ✅

The configuration has been updated to ensure `data.sql` runs **AFTER** Hibernate creates the tables:

### File: `application-dev.yml`
```yaml
spring:
  jpa:
    hibernate:
      ddl-auto: create-drop  # Creates tables on startup
    defer-datasource-initialization: true  # Key fix: Ensures data.sql runs AFTER table creation
  
  sql:
    init:
      mode: always  # Always run data.sql in dev mode
```

### File: `application-prod.yml`
```yaml
spring:
  sql:
    init:
      mode: never  # Don't run data.sql in production (PostgreSQL)
```

## How to Run in IntelliJ

### Step 1: Clean and Rebuild
1. **Build** → **Clean Project**
2. **Build** → **Rebuild Project**

### Step 2: Run Application
1. Locate: `src/main/java/com/example/Property_Service/PropertyServiceApplication.java`
2. **Right-click** → **Run 'PropertyServiceApplication'**

### Step 3: Verify Success
You should see in the console:
```
Started PropertyServiceApplication in X.XXX seconds (process running on port 8081)
```

## What Gets Loaded

When you run with **dev profile** (default), `data.sql` automatically inserts **8 sample properties**:

1. Luxury Villa in Downtown (₹1.5 Cr) - FEATURED
2. Cozy Apartment in IT Park (₹75 Lakh) - FEATURED
3. Spacious House for Rent (₹45,000/month)
4. Commercial Space in Business District (₹2.5 Cr) - FEATURED
5. Budget Studio Apartment (₹35 Lakh)
6. Premium Penthouse (₹4.5 Cr) - SOLD
7. Farmhouse near City (₹3.5 Cr) - FEATURED
8. Modern Office Complex (₹5.5 Cr) - RENTED

## Test the Application

### Option 1: Using H2 Console
1. Open browser: http://localhost:8081/h2-console
2. Connection details:
   - JDBC URL: `jdbc:h2:mem:property_db`
   - Username: `sa`
   - Password: (leave blank)
3. Click **Connect**
4. Run query: `SELECT * FROM property;`

### Option 2: Using REST API
1. Open browser or Postman
2. GET http://localhost:8081/api/properties
3. You should see 8 properties in JSON format

## Still Having Issues?

### If IntelliJ doesn't pick up changes:

1. **Invalidate Caches:**
   - File → Invalidate Caches... → **Invalidate and Restart**

2. **Reimport Maven Project:**
   - Right-click on `pom.xml` → Maven → **Reload Project**

3. **Check Run Configuration:**
   - Run → Edit Configurations
   - Make sure **Active profiles** is empty (uses default: `dev`)
   - Or set to: `dev`

4. **Verify Lombok Plugin:**
   - Settings → Plugins → Search "Lombok" → Install if not present
   - Settings → Build → Compiler → Annotation Processors → **Enable annotation processing**

### If you see compilation errors:

1. **Clean Maven:**
   ```
   mvn clean install
   ```

2. **In IntelliJ Terminal:**
   ```powershell
   .\mvnw.cmd clean install
   ```

## Running with PostgreSQL (Production)

If you want to test with PostgreSQL instead:

1. **Edit Run Configuration:**
   - Run → Edit Configurations
   - Environment variables: `SPRING_PROFILES_ACTIVE=prod`
   - Or VM options: `-Dspring.profiles.active=prod`

2. **Make sure PostgreSQL database exists:**
   - Database name: `property_db`
   - Tables will be auto-created by Hibernate

## Configuration Summary

| Profile | Database | Auto-create Tables | Load data.sql | Sample Data |
|---------|----------|-------------------|---------------|-------------|
| **dev** (default) | H2 (in-memory) | ✅ Yes | ✅ Yes | ✅ 8 properties |
| **prod** | PostgreSQL | ✅ Yes | ❌ No | ❌ Empty DB |

## Key Files Modified

✅ `application-dev.yml` - Added `defer-datasource-initialization: true` and `sql.init.mode: always`  
✅ `application-prod.yml` - Added `sql.init.mode: never`  
✅ `data.sql` - Uses individual INSERT statements (H2 compatible)

---

**Your application should now run perfectly in IntelliJ!** 🚀

If you still encounter issues, check the **Console output** in IntelliJ for specific error messages.
