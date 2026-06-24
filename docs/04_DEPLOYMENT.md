# Health Risk Predictor - Deployment Guide

## Local Deployment

### Prerequisites
- Java 17 or higher
- Maven 3.6+
- MySQL 8.0 or higher
- 4GB RAM minimum

### Step-by-Step Installation

#### 1. Clone the Repository
```bash
git clone https://github.com/your-username/health-risk-predictor.git
cd health-risk-predictor
```

#### 2. Install MySQL
Download and install MySQL from: https://dev.mysql.com/downloads/installer/

#### 3. Create Database
```sql
CREATE DATABASE health_risk_db;
```

#### 4. Configure Application
Edit `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/health_risk_db?useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=your_password
```

#### 5. Build the Application
```bash
mvn clean package
```

#### 6. Run the Application
```bash
mvn spring-boot:run
```

Or run the JAR file:
```bash
java -jar target/health-risk-predictor-1.0.0.jar
```

#### 7. Access the Application
Open browser and navigate to: http://localhost:8080

## Cloud Deployment

### Deploy to Heroku

#### Prerequisites
- Heroku account
- Heroku CLI installed
- Git installed

#### Steps

1. **Login to Heroku**
   ```bash
   heroku login
   ```

2. **Create Heroku App**
   ```bash
   heroku create health-risk-predictor-<yourname>
   ```

3. **Add PostgreSQL Database**
   ```bash
   heroku addons:create heroku-postgresql:hobby-dev
   ```

4. **Configure Database URL**
   ```bash
   heroku config:set SPRING_DATASOURCE_URL=<DATABASE_URL>
   heroku config:set SPRING_DATASOURCE_USERNAME=<USERNAME>
   heroku config:set SPRING_DATASOURCE_PASSWORD=<PASSWORD>
   ```

5. **Deploy**
   ```bash
   git push heroku main
   ```

6. **Open Application**
   ```bash
   heroku open
   ```

### Deploy to Render

#### Steps

1. **Create Render Account**
   Visit https://render.com and create an account

2. **Create New Web Service**
   - Click "New +" → "Web Service"
   - Connect your GitHub repository

3. **Configure Service**
   - Build Command: `mvn clean package`
   - Start Command: `java -jar target/health-risk-predictor-1.0.0.jar`
   - Environment: Java 17
   - Region: Choose closest region

4. **Add Database**
   - Click "New +" → "PostgreSQL"
   - Configure database settings
   - Copy database URL

5. **Set Environment Variables**
   - SPRING_DATASOURCE_URL
   - SPRING_DATASOURCE_USERNAME
   - SPRING_DATASOURCE_PASSWORD
   - SPRING_JPA_HIBERNATE_DDL_AUTO: update

6. **Deploy**
   Click "Create Web Service"

### Deploy to AWS EC2

#### Steps

1. **Launch EC2 Instance**
   - Choose Amazon Linux 2 AMI
   - Instance type: t2.micro (free tier eligible)
   - Configure security group to allow ports 22, 8080

2. **Connect to Instance**
   ```bash
   ssh -i "your-key.pem" ec2-user@your-instance-public-dns
   ```

3. **Install Java**
   ```bash
   sudo yum update -y
   sudo yum install java-17-amazon-corretto-devel -y
   ```

4. **Install MySQL**
   ```bash
   sudo yum install mysql-server -y
   sudo systemctl start mysqld
   sudo systemctl enable mysqld
   ```

5. **Create Database**
   ```sql
   CREATE DATABASE health_risk_db;
   ```

6. **Deploy Application**
   ```bash
   git clone https://github.com/your-username/health-risk-predictor.git
   cd health-risk-predictor
   mvn clean package
   nohup java -jar target/health-risk-predictor-1.0.0.jar > app.log 2>&1 &
   ```

7. **Access Application**
   Navigate to: http://your-instance-public-dns:8080

## Docker Deployment

### Create Dockerfile
```dockerfile
FROM openjdk:17-jdk-slim
WORKDIR /app
COPY target/health-risk-predictor-1.0.0.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
```

### Build and Run
```bash
docker build -t health-risk-predictor .
docker run -p 8080:8080 health-risk-predictor
```

## Environment Variables

| Variable | Description | Default |
|----------|-------------|---------|
| SERVER_PORT | Application port | 8080 |
| SPRING_DATASOURCE_URL | Database URL | localhost:3306/health_risk_db |
| SPRING_DATASOURCE_USERNAME | Database username | root |
| SPRING_DATASOURCE_PASSWORD | Database password | root |
| SPRING_JPA_HIBERNATE_DDL_AUTO | Database schema strategy | update |

## Monitoring

### View Application Logs
```bash
# Local
tail -f app.log

# Heroku
heroku logs --tail

# Render
Check logs in dashboard
```

### Health Check Endpoint
```
GET /api/health
```

## Troubleshooting

### Common Issues

1. **Port Already in Use**
   ```bash
   # Change port in application.properties
   server.port=8081
   ```

2. **Database Connection Failed**
   - Verify database is running
   - Check credentials in application.properties
   - Ensure database exists

3. **Memory Issues**
   ```bash
   java -Xmx512m -jar target/health-risk-predictor-1.0.0.jar
   ```

## Maintenance

### Backup Database
```bash
mysqldump -u root -p health_risk_db > backup.sql
```

### Restore Database
```bash
mysql -u root -p health_risk_db < backup.sql
```

### Update Application
```bash
git pull origin main
mvn clean package
# Restart application
```

## Performance Optimization

1. **Database Indexing**
   - Add indexes on frequently queried columns
   - Optimize slow queries

2. **Caching**
   - Implement Redis for session caching
   - Cache frequently accessed data

3. **Compression**
   - Enable GZIP compression
   - Optimize static assets

4. **Connection Pooling**
   - Configure HikariCP settings
   - Optimize pool size

## Security Best Practices

1. **Use HTTPS**
2. **Implement Rate Limiting**
3. **Enable CORS Properly**
4. **Regular Security Audits**
5. **Keep Dependencies Updated**

---

**Note**: This deployment guide covers basic setup. For production environments, implement proper security measures, monitoring, and backup strategies.
