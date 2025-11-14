# Running Property-Service in IntelliJ IDEA

## Quick Start

### Option 1: Run with Default Profile (Development - H2 Database)

1. **Open the project** in IntelliJ IDEA
2. **Locate** `PropertyServiceApplication.java` in:
   ```
   src/main/java/com/example/Property_Service/PropertyServiceApplication.java
   ```
3. **Right-click** on the file → **Run 'PropertyServiceApplication'**
4. The application will start with:
   - Profile: `dev` (H2 in-memory database)
   - Port: `8081`
   - Sample data automatically loaded
   - H2 Console: http://localhost:8081/h2-console

### Option 2: Run with Production Profile (PostgreSQL)

1. **Edit Run Configuration:**
   - Click on the dropdown next to the Run button
   - Select **Edit Configurations...**
   - Under **Environment variables**, add:
     ```
     SPRING_PROFILES_ACTIVE=prod
     ```
   - Click **OK**

2. **Or use VM Options:**
   - In Run Configuration, add to **VM options**:
     ```
     -Dspring.profiles.active=prod
     ```

3. **Click Run**

### Option 3: Using Maven in IntelliJ

1. Open the **Maven** tool window (View → Tool Windows → Maven)
2. Expand **Property-Service → Plugins → spring-boot**
3. **Right-click** on **spring-boot:run** → **Run Maven Build**

## Troubleshooting

### If data.sql fails to load:

The issue is that `data.sql` runs before Hibernate creates tables. This is already fixed with:
```yaml
spring:
  jpa:
    defer-datasource-initialization: true
```

### If you see "Table PROPERTY not found":

1. **Clean and rebuild:**
   - Build → Clean Project
   - Build → Rebuild Project

2. **Invalidate caches:**
   - File → Invalidate Caches... → Invalidate and Restart

3. **Check active profile:**
   - Make sure `dev` profile is active (default)
   - Or specify: `-Dspring.profiles.active=dev`

## Verify Application is Running

Once started, you should see:
```
Started PropertyServiceApplication in X.XXX seconds
Tomcat started on port 8081 (http)
```

### Test the API:

1. **Get all properties:**
   ```
   GET http://localhost:8081/api/properties
   ```

2. **H2 Console** (dev profile only):
   - URL: http://localhost:8081/h2-console
   - JDBC URL: `jdbc:h2:mem:property_db`
   - Username: `sa`
   - Password: (leave blank)

## Configuration Files

- **application.yml** - Main config (default profile: dev, port: 8081)
- **application-dev.yml** - H2 development database
- **application-prod.yml** - PostgreSQL production database
- **data.sql** - Sample data (auto-loaded in dev mode)

## Profiles

| Profile | Database | Sample Data | H2 Console |
|---------|----------|-------------|------------|
| dev     | H2 (in-memory) | ✅ Auto-loaded | ✅ Enabled |
| prod    | PostgreSQL | ❌ Disabled | ❌ Disabled |

## Common IntelliJ Issues

### Issue: "Cannot resolve symbol 'Property'"
**Solution:** 
- Enable annotation processing: Settings → Build, Execution, Deployment → Compiler → Annotation Processors → Enable annotation processing

### Issue: "Lombok not working"
**Solution:**
- Install Lombok plugin: Settings → Plugins → search for "Lombok" → Install
- Enable annotation processing (see above)

### Issue: Application starts but no endpoints work
**Solution:**
- Check the port isn't already in use
- Verify Tomcat started successfully in console logs
- Check firewall settings

## Environment Variables (Optional)

For production deployment, you can set:
```
SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5432/property_db
DB_USERNAME=postgres
DB_PASSWORD=root
SPRING_PROFILES_ACTIVE=prod
```
