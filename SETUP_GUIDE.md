# Health Risk Predictor - Setup Guide

## Quick Start (5 Minutes)

### Prerequisites Check
```bash
# Check Java version
java -version

# Check Maven version
mvn -version

# Check MySQL is running
mysql --version
```

### Step 1: Database Setup (2 minutes)

```bash
# Login to MySQL
mysql -u root -p

# Run the setup script
source database-setup.sql

# Exit MySQL
exit
```

### Step 2: Configure Application (1 minute)

Edit `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/health_risk_db?useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=your_mysql_password
```

### Step 3: Build and Run (2 minutes)

```bash
# Build the project
mvn clean package

# Run the application
mvn spring-boot:run
```

### Step 4: Access Application

Open your browser and go to:
```
http://localhost:8080
```

## Detailed Setup Instructions

### Prerequisites Installation

#### Java 17 Installation

**Windows:**
1. Download from: https://adoptium.net/
2. Install and set JAVA_HOME
3. Add to PATH

**Mac:**
```bash
brew install openjdk@17
```

**Linux:**
```bash
sudo apt install openjdk-17-jdk
```

#### Maven Installation

**Windows:**
1. Download from: https://maven.apache.org/download.cgi
2. Extract and set M2_HOME
3. Add to PATH

**Mac:**
```bash
brew install maven
```

**Linux:**
```bash
sudo apt install maven
```

#### MySQL Installation

**Windows:**
1. Download from: https://dev.mysql.com/downloads/installer/
2. Install with default settings
3. Set root password

**Mac:**
```bash
brew install mysql
brew services start mysql
```

**Linux:**
```bash
sudo apt install mysql-server
sudo systemctl start mysql
sudo systemctl enable mysql
```

### Database Configuration

#### Create Database Manually

```sql
CREATE DATABASE health_risk_db;
USE health_risk_db;

-- Create users table
CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    first_name VARCHAR(50),
    last_name VARCHAR(50),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Create health_assessments table
CREATE TABLE health_assessments (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    age INT NOT NULL,
    weight DECIMAL(5,2) NOT NULL,
    height DECIMAL(5,2) NOT NULL,
    bmi DECIMAL(5,2) NOT NULL,
    systolic_bp INT NOT NULL,
    diastolic_bp INT NOT NULL,
    glucose_level DECIMAL(6,2),
    cholesterol_level DECIMAL(6,2),
    risk_score DECIMAL(5,2) NOT NULL,
    risk_level VARCHAR(20) NOT NULL,
    assessment_date DATE NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);
```

### Application Configuration

#### application.properties

```properties
# Server Configuration
server.port=8080

# Database Configuration
spring.datasource.url=jdbc:mysql://localhost:3306/health_risk_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
spring.datasource.username=root
spring.datasource.password=your_password
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# JPA Configuration
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQL8Dialect
spring.jpa.properties.hibernate.format_sql=true

# Logging
logging.level.org.springframework=INFO
logging.level.com.healthpredictor=DEBUG
```

### Running the Application

#### Option 1: Using Maven

```bash
mvn spring-boot:run
```

#### Option 2: Build JAR and Run

```bash
# Build the JAR
mvn clean package

# Run the JAR
java -jar target/health-risk-predictor-1.0.0.jar
```

#### Option 3: Using IDE

1. Import project as Maven project
2. Run HealthRiskPredictorApplication.java
3. Right-click → Run As → Java Application

### Troubleshooting

#### Port Already in Use

```bash
# Find process using port 8080
lsof -i :8080

# Kill the process
kill -9 <PID>

# Or change port in application.properties
server.port=8081
```

#### Database Connection Failed

```properties
# Check MySQL is running
sudo systemctl status mysql

# Verify credentials
mysql -u root -p

# Test connection
telnet localhost 3306
```

#### Memory Issues

```bash
# Increase heap size
java -Xmx512m -jar target/health-risk-predictor-1.0.0.jar
```

#### Maven Build Failed

```bash
# Clean and rebuild
mvn clean install -U

# Skip tests if needed
mvn clean install -DskipTests
```

### Verification

#### Test API Endpoints

```bash
# Test health endpoint
curl http://localhost:8080/api/assessments

# Test registration
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{"username":"testuser","email":"test@example.com","password":"password123"}'
```

#### Test Web Interface

1. Open browser to http://localhost:8080
2. Try registering a new user
3. Try logging in
4. Create a health assessment

### Development Setup

#### IDE Configuration

**IntelliJ IDEA:**
1. Import project as Maven project
2. Configure JDK 17
3. Enable annotation processing
4. Install Lombok plugin

**Eclipse:**
1. Import as existing Maven project
2. Configure JDK
3. Install Lombok plugin

#### Database Tools

- **MySQL Workbench**: GUI for database management
- **DBeaver**: Universal database tool
- **DataGrip**: Professional database IDE

### Production Deployment

#### Environment Variables

```bash
export SPRING_DATASOURCE_URL=jdbc:mysql://prod-db:3306/health_risk_db
export SPRING_DATASOURCE_USERNAME=prod_user
export SPRING_DATASOURCE_PASSWORD=prod_password
export SERVER_PORT=8080
```

#### Docker Deployment

```bash
# Build Docker image
docker build -t health-risk-predictor .

# Run container
docker run -p 8080:8080 health-risk-predictor
```

### Common Issues and Solutions

#### Issue: "Cannot load driver class"
**Solution:** Add MySQL dependency to pom.xml

#### Issue: "Table doesn't exist"
**Solution:** Run database-setup.sql or enable ddl-auto=update

#### Issue: "Access denied for user"
**Solution:** Verify database credentials in application.properties

#### Issue: "CORS policy error"
**Solution:** Check CORS configuration in SecurityConfig.java

### Next Steps

1. ✅ Application running successfully
2. ✅ Database connected
3. ✅ API endpoints working
4. ✅ Web interface accessible

### Getting Started with the App

1. **Register** a new account
2. **Login** with your credentials
3. **Fill out** the health assessment form
4. **View** your risk score and recommendations
5. **Check history** of your assessments

---

**Need Help?** Check the README.md or docs/ directory for more information.
