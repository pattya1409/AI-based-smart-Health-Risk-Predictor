# Health Risk Predictor

A web-based application to predict health risks based on user parameters including age, BMI, blood pressure, glucose levels, and lifestyle factors.

## 📋 Table of Contents

- [Features](#features)
- [Technology Stack](#technology-stack)
- [Project Structure](#project-structure)
- [Installation](#installation)
- [Usage](#usage)
- [API Documentation](#api-documentation)
- [Testing](#testing)
- [Deployment](#deployment)
- [Screenshots](#screenshots)
- [Contributing](#contributing)
- [License](#license)

## ✨ Features

- **User Authentication**: Secure registration and login system
- **Health Assessment**: Calculate BMI and assess health risks
- **Risk Calculation**: Advanced algorithm for health risk prediction
- **Data Persistence**: Store and retrieve assessment history
- **Responsive UI**: Mobile-friendly interface
- **Real-time Calculations**: Instant BMI and risk score calculations
- **Health Recommendations**: Personalized health advice based on assessment

## 🛠 Technology Stack

### Backend
- Java 17
- Spring Boot 3.2.0
- Spring Security
- Spring Data JPA
- MySQL 8.0
- Maven

### Frontend
- HTML5
- CSS3
- JavaScript (Vanilla)
- Bootstrap 5.3
- Font Awesome 6.4

## 📁 Project Structure

```
health-risk-predictor/
├── src/
│   ├── main/
│   │   ├── java/com/healthpredictor/
│   │   │   ├── controller/          # REST API controllers
│   │   │   ├── service/             # Business logic services
│   │   │   ├── repository/          # JPA repositories
│   │   │   ├── model/               # Entity classes
│   │   │   ├── dto/                 # Data Transfer Objects
│   │   │   ├── config/              # Configuration classes
│   │   │   └── exception/           # Exception handlers
│   │   └── resources/
│   │       ├── static/              # Frontend files
│   │       │   ├── css/
│   │       │   ├── js/
│   │       │   └── index.html
│   │       └── application.properties
│   └── test/
│       └── java/com/healthpredictor/
│           └── service/             # Unit tests
│           └── controller/          # Integration tests
├── docs/                            # Documentation
├── pom.xml                          # Maven configuration
└── README.md                        # Project documentation
```

## 🚀 Installation

### Prerequisites

- Java 17 or higher
- Maven 3.6+
- MySQL 8.0 or higher
- Node.js (for frontend development)

### Steps

1. **Clone the repository**
   ```bash
   git clone https://github.com/your-username/health-risk-predictor.git
   cd health-risk-predictor
   ```

2. **Create MySQL database**
   ```sql
   CREATE DATABASE health_risk_db;
   ```

3. **Configure database connection**
   
   Edit `src/main/resources/application.properties`:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/health_risk_db?useSSL=false&serverTimezone=UTC
   spring.datasource.username=your_username
   spring.datasource.password=your_password
   ```

4. **Build and run the application**
   ```bash
   mvn spring-boot:runjava -jar target\health-risk-predictor-1.0.0.jar
   ```

5. **Access the application**
   
   Open your browser and navigate to:
   ```
   http://localhost:8080
   ```

## 📖 Usage

### User Registration

1. Click on "Register here" link
2. Fill in the registration form:
   - First Name
   - Last Name
   - Username
   - Email
   - Password
   - Confirm Password
3. Click "Register" button

### Health Assessment

1. Login with your credentials
2. Fill in the health assessment form:
   - Age
   - Gender
   - Weight (kg)
   - Height (m)
   - Systolic BP
   - Diastolic BP
   - Glucose Level (optional)
   - Cholesterol Level (optional)
3. Click "Calculate Risk" button
4. View your risk score and recommendations

### View History

1. Navigate to the dashboard
2. View recent assessments in the sidebar
3. See your total assessment count

## 🔌 API Documentation

### Authentication Endpoints

#### Register User
```
POST /api/auth/register
Content-Type: application/json

Request Body:
{
    "username": "johndoe",
    "email": "john@example.com",
    "password": "password123",
    "firstName": "John",
    "lastName": "Doe"
}

Response:
{
    "id": 1,
    "username": "johndoe",
    "email": "john@example.com",
    "firstName": "John",
    "lastName": "Doe"
}
```

#### Get Current User
```
GET /api/auth/me
Authorization: Basic <base64(username:password)>

Response:
{
    "id": 1,
    "username": "johndoe",
    "email": "john@example.com",
    "firstName": "John",
    "lastName": "Doe"
}
```

### Assessment Endpoints

#### Create Assessment
```
POST /api/assessments
Content-Type: application/json

Request Body:
{
    "age": 30,
    "weight": 70.0,
    "height": 1.75,
    "systolicBp": 120,
    "diastolicBp": 80,
    "glucoseLevel": 95.0,
    "cholesterolLevel": 180.0
}

Response:
{
    "id": 1,
    "userId": 1,
    "age": 30,
    "weight": 70.0,
    "height": 1.75,
    "bmi": 22.86,
    "systolicBp": 120,
    "diastolicBp": 80,
    "glucoseLevel": 95.0,
    "cholesterolLevel": 180.0,
    "riskScore": 15.0,
    "riskLevel": "Low",
    "assessmentDate": "2024-01-15"
}
```

#### Get All Assessments
```
GET /api/assessments
Authorization: Basic <base64(username:password)>

Response:
[
    {
        "id": 1,
        "userId": 1,
        "age": 30,
        "weight": 70.0,
        "height": 1.75,
        "bmi": 22.86,
        "systolicBp": 120,
        "diastolicBp": 80,
        "glucoseLevel": 95.0,
        "cholesterolLevel": 180.0,
        "riskScore": 15.0,
        "riskLevel": "Low",
        "assessmentDate": "2024-01-15"
    }
]
```

#### Search Assessments
```
GET /api/assessments/search?date=2024-01-15&riskLevel=Low
Authorization: Basic <base64(username:password)>
```

## 🧪 Testing

### Run Unit Tests
```bash
mvn test
```

### Run Integration Tests
```bash
mvn test -Dtest=HealthAssessmentControllerTest
```

### Test Coverage
The project includes unit tests for:
- BMI calculation
- Risk score calculation
- Risk level determination
- API endpoints

## ☁️ Deployment

### Deploy to Heroku

1. Create a Heroku account
2. Install Heroku CLI
3. Login to Heroku:
   ```bash
   heroku login
   ```
4. Create a new app:
   ```bash
   heroku create your-app-name
   ```
5. Add MySQL database:
   ```bash
   heroku addons:create heroku-postgresql:hobby-dev
   ```
6. Deploy:
   ```bash
   git push heroku main
   ```

### Deploy to Render

1. Create a Render account
2. Create a new Web Service
3. Connect your GitHub repository
4. Set build command: `mvn clean package`
5. Set start command: `java -jar target/health-risk-predictor-1.0.0.jar`
6. Add environment variables for database connection
7. Deploy

## 📸 Screenshots

### Login Page
![Login Page](docs/screenshots/login.png)

### Registration Page
![Registration Page](docs/screenshots/registration.png)

### Dashboard
![Dashboard](docs/screenshots/dashboard.png)

### Assessment Form
![Assessment Form](docs/screenshots/assessment.png)

### Results
![Results](docs/screenshots/results.png)

## 🤝 Contributing

Contributions are welcome! Please follow these steps:

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 👥 Authors

- [Your Name] - Initial work

## 🙏 Acknowledgments

- Spring Boot team for the amazing framework
- Bootstrap team for the UI framework
- Font Awesome for the icons

## 📞 Support

For support, email support@healthriskpredictor.com or open an issue on GitHub.

---

**Built with ❤️ using Spring Boot and Bootstrap**
