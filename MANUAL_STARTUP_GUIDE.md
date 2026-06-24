# Health Risk Predictor - Manual Startup Guide

## Quick Start (Copy & Paste)

Open PowerShell and run this command:

```powershell
cd "d:\intership clg report\HealthRiskPredictor" ; mvn -D"spring-boot.run.arguments=--server.port=8081" spring-boot:run
```

Then access the application at: **http://localhost:8081**

---

## Prerequisites

Before running the project, verify you have:

### 1. Java Development Kit (JDK)
- **Required Version:** Java 24 or higher
- **Current Installation:** `C:\Program Files\Java\jdk-24`
- **Verify Installation:**
  ```powershell
  java -version
  ```
  You should see: `java 24.0.2`

### 2. Maven Build Tool
- **Required Version:** Maven 3.9.x or higher
- **Current Installation:** One of:
  - `C:\maven\maven-3.9.15\bin`
  - `C:\Users\DELL\tools\apache-maven-3.9.11\bin`
- **Verify Installation:**
  ```powershell
  mvn -version
  ```
  You should see: `Apache Maven 3.9.x`

---

## Step-by-Step Manual Startup

### Step 1: Navigate to Project Directory
```powershell
cd "d:\intership clg report\HealthRiskPredictor"
```

### Step 2: Build the Project (Optional - Only if changes made)
```powershell
mvn clean install
```
This compiles all code and resolves dependencies. Skip this if no code changes were made.

### Step 3: Run the Application
Choose one of the following commands:

#### **Option A: With Custom Port 8081** (Recommended)
```powershell
mvn -D"spring-boot.run.arguments=--server.port=8081" spring-boot:run
```

#### **Option B: Default Port 8080**
```powershell
mvn spring-boot:run
```

#### **Option C: Run Pre-Built JAR**
```powershell
java -jar target\health-risk-predictor-1.0.0.jar
```

### Step 4: Verify Server Started
Look for this message in the terminal:
```
Tomcat started on port 8081 (http) with context path '/'
Started HealthRiskPredictorApplication in X.XX seconds
```

---

## Access the Application

Once running, open your browser and go to:

| Feature | URL |
|---------|-----|
| **Main Application** | http://localhost:8081 |
| **H2 Database Console** | http://localhost:8081/h2-console |
| **Login/Register** | http://localhost:8081 (included in main page) |

---

## How to Stop the Application

In the PowerShell terminal where the application is running:
- Press `Ctrl + C`

The server will shut down gracefully.

---

## Troubleshooting

### Issue: Port Already in Use
If port 8081 is already in use:
```powershell
# Find what process is using port 8081
netstat -ano | findstr :8081

# Kill the process (replace PID with actual process ID)
taskkill /F /PID <PID>
```

Then try running again or use a different port:
```powershell
mvn -D"spring-boot.run.arguments=--server.port=8082" spring-boot:run
```

### Issue: Maven Not Found
If you get "mvn is not recognized":
1. Add Maven to your PATH environment variable
2. Or use the full path:
   ```powershell
   C:\maven\maven-3.9.15\bin\mvn spring-boot:run
   ```

### Issue: Java Not Found
If you get "java is not recognized":
1. Add Java to your PATH environment variable
2. Or use the full path:
   ```powershell
   C:\Program Files\Java\jdk-24\bin\java -jar target\health-risk-predictor-1.0.0.jar
   ```

### Issue: BUILD FAILURE
If Maven build fails:
```powershell
# Clear Maven cache and rebuild
mvn clean install -U

# Then run
mvn -D"spring-boot.run.arguments=--server.port=8081" spring-boot:run
```

---

## Test the Application

### Method 1: Browser Testing
1. Go to http://localhost:8081
2. Click "Register" and create a new account
3. Login with your credentials
4. Create a health assessment
5. View your risk prediction

### Method 2: Run Unit Tests
```powershell
# Run all tests
mvn test

# Run specific test file
mvn test -Dtest=HealthAssessmentControllerTest

# Run all tests with coverage
mvn test jacoco:report
```

### Method 3: Using curl/Postman

**Register a user:**
```powershell
curl -X POST http://localhost:8081/api/auth/register `
  -H "Content-Type: application/json" `
  -d '{
    "username":"testuser",
    "password":"password123",
    "email":"test@example.com",
    "firstName":"Test",
    "lastName":"User"
  }'
```

**Login:**
```powershell
curl -X POST http://localhost:8081/api/auth/login `
  -H "Content-Type: application/json" `
  -d '{
    "username":"testuser",
    "password":"password123"
  }'
```

---

## Important Notes

- **Database:** H2 in-memory database (data is reset on each restart)
- **Port:** Default is 8080, but configured for 8081 to avoid conflicts
- **Java Version:** Project requires Java 24 (not backward compatible with Java 17)
- **Build Time:** First build ~30-60 seconds, subsequent runs ~5-10 seconds
- **Dependencies:** All Maven dependencies are automatically downloaded from Maven Central

---

## Project Structure

```
HealthRiskPredictor/
├── src/main/java/com/healthpredictor/    # Java source code
│   ├── controller/                       # REST API endpoints
│   ├── service/                          # Business logic
│   ├── model/                            # JPA entities
│   ├── repository/                       # Database access
│   └── config/                           # Spring Security config
├── src/main/resources/
│   ├── application.properties            # Spring configuration
│   └── static/                           # HTML, CSS, JavaScript
├── src/test/java/                        # Unit & integration tests
├── target/                               # Compiled classes & JAR
├── pom.xml                               # Maven configuration
└── MANUAL_STARTUP_GUIDE.md              # This file
```

---

## Environment Information

- **OS:** Windows 10/11
- **JDK:** Java 24.0.2
- **Maven:** 3.9.15
- **Spring Boot:** 3.3.4
- **Spring Framework:** 6.1.13
- **Database:** H2 (in-memory)
- **Application Server:** Apache Tomcat 10.1.30

---

## Additional Resources

- **Application Summary:** See `PROJECT_SUMMARY.md`
- **Full Documentation:** See `docs/` directory
- **Setup Instructions:** See `SETUP_GUIDE.md`
- **Requirements:** See `docs/01_REQUIREMENTS.md`

---

**Last Updated:** 2026-06-15  
**Status:** Application tested and verified working ✓
