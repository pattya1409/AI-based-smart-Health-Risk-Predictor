# Health Risk Predictor - Requirements Document

## 1. Problem Statement
Develop a web-based Health Risk Predictor application that helps users assess their health risks based on various parameters like age, BMI, blood pressure, glucose levels, and lifestyle factors. The application will provide personalized health recommendations and risk assessments.

## 2. Functional Requirements

### FR-1: User Authentication
- FR-1.1: User registration with email verification
- FR-1.2: User login with secure password validation
- FR-1.3: User logout functionality
- FR-1.4: Password reset capability

### FR-2: Health Assessment
- FR-2.1: Input user health parameters (age, weight, height, blood pressure, etc.)
- FR-2.2: Calculate BMI automatically
- FR-2.3: Assess health risks based on input parameters
- FR-2.4: Generate risk assessment report

### FR-3: Data Management
- FR-3.1: Store user profiles
- FR-3.2: Store health assessment records
- FR-3.3: Retrieve historical assessment data
- FR-3.4: Update user profile information
- FR-3.5: Delete assessment records

### FR-4: Search and Filter
- FR-4.1: Search assessments by date
- FR-4.2: Filter assessments by risk level
- FR-4.3: Sort assessments by various criteria

## 3. Non-Functional Requirements

### NFR-1: Performance
- Response time < 2 seconds for API calls
- Support up to 1000 concurrent users
- Database queries optimized

### NFR-2: Security
- Password hashing using BCrypt
- HTTPS for all communications
- Input validation and sanitization
- SQL injection prevention

### NFR-3: Usability
- Responsive UI for desktop and mobile
- Intuitive user interface
- Clear error messages

### NFR-4: Maintainability
- Clean code with proper documentation
- Modular architecture
- Unit test coverage > 80%

### NFR-5: Scalability
- RESTful API design
- Database normalization
- Caching mechanisms

## 4. User Roles
- **User**: Can register, login, perform health assessments, view history
- **Admin**: All user capabilities + manage users

## 5. Assumptions
- Users have basic health knowledge
- Input data is accurate
- Internet connection available

## 6. Constraints
- Must work on modern browsers
- Free tier database hosting
- 3-month development timeline
