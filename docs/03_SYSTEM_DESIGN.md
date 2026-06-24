# Health Risk Predictor - System Design

## High-Level Architecture

```
┌─────────────────────────────────────────────────────────────┐
│                        CLIENT LAYER                         │
│              (HTML/CSS/JavaScript - Browser)                │
└─────────────────────────────────────────────────────────────┘
                              │
                              ▼
┌─────────────────────────────────────────────────────────────┐
│                      APPLICATION LAYER                      │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐      │
│  │  Controller  │  │   Service    │  │ Repository   │      │
│  │  (MVC)       │  │   Layer      │  │  (JPA)       │      │
│  └──────────────┘  └──────────────┘  └──────────────┘      │
└─────────────────────────────────────────────────────────────┘
                              │
                              ▼
┌─────────────────────────────────────────────────────────────┐
│                       DATA LAYER                            │
│                  MySQL Database                             │
└─────────────────────────────────────────────────────────────┘
```

## Component Description

### Controller Layer
- Handles HTTP requests and responses
- Validates input data
- Delegates to service layer
- Returns appropriate HTTP status codes

### Service Layer
- Business logic implementation
- Data validation
- Risk calculation algorithms
- Transaction management

### Repository Layer
- JPA interfaces for database operations
- Custom query methods
- Data persistence and retrieval

### Model Layer
- Entity classes representing database tables
- Data transfer objects (DTOs)
- Validation annotations

## Database Schema

### Tables

#### users
- id (BIGINT, PRIMARY KEY, AUTO_INCREMENT)
- username (VARCHAR(50), UNIQUE, NOT NULL)
- email (VARCHAR(100), UNIQUE, NOT NULL)
- password (VARCHAR(255), NOT NULL)
- first_name (VARCHAR(50))
- last_name (VARCHAR(50))
- created_at (TIMESTAMP)
- updated_at (TIMESTAMP)

#### health_assessments
- id (BIGINT, PRIMARY KEY, AUTO_INCREMENT)
- user_id (BIGINT, FOREIGN KEY)
- age (INT)
- weight (DECIMAL(5,2))
- height (DECIMAL(5,2))
- bmi (DECIMAL(5,2))
- systolic_bp (INT)
- diastolic_bp (INT)
- glucose_level (DECIMAL(6,2))
- cholesterol_level (DECIMAL(6,2))
- risk_score (DECIMAL(5,2))
- risk_level (VARCHAR(20))
- assessment_date (DATE)
- created_at (TIMESTAMP)

#### risk_factors
- id (BIGINT, PRIMARY KEY, AUTO_INCREMENT)
- name (VARCHAR(100))
- description (TEXT)
- threshold_value (DECIMAL(10,2))
- risk_increase (DECIMAL(5,2))

## API Endpoints

### Authentication
- POST /api/auth/register - User registration
- POST /api/auth/login - User login
- POST /api/auth/logout - User logout

### Health Assessments
- GET /api/assessments - Get all assessments
- GET /api/assessments/{id} - Get assessment by ID
- POST /api/assessments - Create new assessment
- PUT /api/assessments/{id} - Update assessment
- DELETE /api/assessments/{id} - Delete assessment
- GET /api/assessments/search?date={date}&riskLevel={level} - Search assessments

## UI Wireframe Description

### Login/Register Page
- Logo and application title
- Email/Username input field
- Password input field
- Login/Register buttons
- Link to registration/login page

### Dashboard
- Welcome message
- Quick stats (total assessments, average risk)
- Recent assessments list
- Quick assessment button

### Health Assessment Form
- Personal information section (age, gender)
- Physical measurements (weight, height)
- Vital signs (blood pressure)
- Lab results (glucose, cholesterol)
- Submit button
- Clear button

### Assessment Results
- Risk score display
- Risk level indicator (Low/Medium/High)
- Detailed analysis
- Health recommendations
- Save assessment button

### History Page
- Search and filter options
- Assessment cards with key metrics
- View details button
- Delete button

## Technology Stack

### Frontend
- HTML5, CSS3, JavaScript (Vanilla)
- Bootstrap for responsive design
- Font Awesome for icons

### Backend
- Java 17
- Spring Boot 3.x
- Spring Web, Data JPA, Security
- MySQL 8.0
- Maven for dependency management

### Development Tools
- IntelliJ IDEA / Eclipse
- MySQL Workbench
- Postman for API testing
- GitHub for version control
