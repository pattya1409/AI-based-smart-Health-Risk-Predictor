# Health Risk Predictor - Code Standards

## Java Coding Standards

### Naming Conventions

#### Classes
- Use PascalCase for class names
- Class names should be nouns or noun phrases
- Avoid abbreviations unless they are widely known

```java
// Good
public class HealthAssessment
public class UserService
public class AuthController

// Avoid
public class HealthAssessmentServiceClass
public class UserServiceImpl
```

#### Methods
- Use camelCase for method names
- Method names should be verbs or verb phrases
- Use descriptive names that explain what the method does

```java
// Good
public UserDto registerUser(RegisterRequest request)
public double calculateBmi(double weight, double height)
public List<HealthAssessment> getAssessmentsByUser(User user)

// Avoid
public User register(User u)
public double calc(double w, double h)
public List<Assessment> get(User u)
```

#### Variables
- Use camelCase for variable names
- Use descriptive names
- Avoid single-letter variables except for loop counters

```java
// Good
int userCount;
String userName;
double riskScore;

// Avoid
int uc;
String n;
double rs;
```

#### Constants
- Use UPPER_SNAKE_CASE for constants
- Use final keyword
- Make constants public static final

```java
// Good
public static final int MAX_AGE = 150;
public static final double MIN_HEIGHT = 0.5;
public static final String RISK_LEVEL_LOW = "Low";

// Avoid
public final int maxAge = 150;
public static final int MIN_HEIGHT = 0.5;
```

### File Organization

#### Package Structure
```
com.healthpredictor
├── controller/     # REST API controllers
├── service/        # Business logic services
├── repository/     # JPA repositories
├── model/          # Entity classes
├── dto/            # Data Transfer Objects
├── config/         # Configuration classes
└── exception/      # Exception handlers
```

#### File Naming
- Class files: PascalCase.java
- Configuration files: camelCase.properties
- Test files: ClassNameTest.java

### Code Style

#### Braces
- Opening brace on same line as statement
- Closing brace on new line

```java
// Good
if (condition) {
    // code
} else {
    // code
}

// Avoid
if (condition)
{
    // code
}
```

#### Indentation
- Use 4 spaces for indentation
- No tabs

#### Line Length
- Maximum 120 characters per line
- Break long lines logically

#### Comments
- Use Javadoc for public classes and methods
- Use inline comments for complex logic
- Keep comments up to date

```java
/**
 * Calculate BMI from weight and height
 * 
 * @param weight weight in kg
 * @param height height in meters
 * @return calculated BMI value
 */
public static double calculateBmi(double weight, double height) {
    // Implementation
}
```

### Error Handling

#### Exception Handling
- Use specific exception types
- Provide meaningful error messages
- Log exceptions appropriately

```java
// Good
try {
    // code
} catch (ValidationException e) {
    logger.warn("Validation failed: {}", e.getMessage());
    throw new RuntimeException("Invalid input data");
}

// Avoid
try {
    // code
} catch (Exception e) {
    // empty catch
}
```

#### Validation
- Validate input at controller level
- Validate business logic in service layer
- Use Bean Validation annotations

```java
@NotBlank
@Size(min = 3, max = 50)
private String username;

@Min(value = 1, message = "Age must be positive")
@Max(value = 150, message = "Age must be less than 150")
private Integer age;
```

## REST API Standards

### Endpoint Naming
- Use plural nouns for resource collections
- Use hyphens for multi-word names
- Use nouns, not verbs

```http
# Good
GET /api/assessments
POST /api/assessments
GET /api/assessments/{id}

# Avoid
GET /api/getAssessments
POST /api/createAssessment
```

### HTTP Methods
- GET: Retrieve resources
- POST: Create resources
- PUT: Update resources
- DELETE: Remove resources
- PATCH: Partial updates

### Response Codes
- 200: Success (GET, PUT, PATCH)
- 201: Created (POST)
- 204: No Content (DELETE)
- 400: Bad Request
- 401: Unauthorized
- 403: Forbidden
- 404: Not Found
- 500: Internal Server Error

### Request/Response Format
- Use JSON for all requests and responses
- Use consistent field naming (camelCase)
- Include appropriate headers

```json
{
    "id": 1,
    "username": "johndoe",
    "email": "john@example.com"
}
```

## Database Standards

### Table Naming
- Use plural nouns
- Use snake_case
- Prefix with domain if needed

```sql
-- Good
users
health_assessments
risk_factors

-- Avoid
user
healthAssessment
```

### Column Naming
- Use snake_case
- Avoid reserved words
- Be consistent

```sql
-- Good
user_id
created_at
updated_at
risk_score

-- Avoid
userId
createdAt
riskScore
```

### Data Types
- Use appropriate data types
- Use VARCHAR with appropriate length
- Use DECIMAL for monetary values
- Use TIMESTAMP for dates

```sql
-- Good
username VARCHAR(50)
created_at TIMESTAMP
risk_score DECIMAL(5,2)

-- Avoid
username TEXT
created_at VARCHAR(20)
risk_score FLOAT
```

### Indexing
- Add indexes on foreign keys
- Add indexes on frequently queried columns
- Use unique indexes for unique constraints

```sql
-- Good
CREATE INDEX idx_user_id ON health_assessments(user_id);
CREATE UNIQUE INDEX idx_username ON users(username);

-- Avoid
No indexes on frequently queried columns
```

## Frontend Standards

### HTML
- Use semantic HTML5 elements
- Include proper meta tags
- Use proper indentation

```html
<!-- Good -->
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Health Risk Predictor</title>
</head>
<body>
    <nav class="navbar">
        <!-- navigation -->
    </nav>
</body>
</html>

<!-- Avoid -->
<html>
<head>
<title>Health Risk Predictor</title>
</head>
<body>
<div class="nav">
</div>
</body>
</html>
```

### CSS
- Use BEM naming convention
- Organize styles logically
- Use CSS variables for colors

```css
/* Good */
.navbar {
    /* styles */
}

.navbar__brand {
    /* styles */
}

.navbar__link {
    /* styles */
}

/* Avoid */
.nav {
    /* styles */
}
```

### JavaScript
- Use strict mode
- Use const/let instead of var
- Follow naming conventions

```javascript
// Good
const API_BASE_URL = 'http://localhost:8080/api';

function calculateBMI(weight, height) {
    // implementation
}

// Avoid
var API_BASE_URL = 'http://localhost:8080/api';

function calculateBmi(w, h) {
    // implementation
}
```

## Version Control Standards

### Commit Messages
- Use present tense
- Be descriptive
- Follow conventional commits

```
# Good
feat: add health assessment calculation
fix: resolve validation error in registration
docs: update deployment guide
test: add unit tests for risk calculation

# Avoid
fixed bug
added feature
updated code
```

### Branch Naming
- Use descriptive branch names
- Follow naming convention

```
# Good
feature/user-registration
fix/login-validation
docs/update-readme
refactor/risk-calculation

# Avoid
feature1
bugfix
update
```

## Documentation Standards

### Code Comments
- Document public APIs
- Explain complex logic
- Document assumptions

### API Documentation
- Document all endpoints
- Include request/response examples
- Document error responses

### User Documentation
- Clear instructions
- Screenshots where needed
- Troubleshooting section

## Testing Standards

### Unit Tests
- Test one thing per test
- Use descriptive test names
- Follow AAA pattern (Arrange, Act, Assert)

```java
@Test
void testCalculateBmiWithValidData() {
    // Arrange
    double weight = 70.0;
    double height = 1.75;
    
    // Act
    double bmi = HealthAssessmentService.calculateBmi(weight, height);
    
    // Assert
    assertEquals(22.86, bmi, 0.01);
}
```

### Integration Tests
- Test real integrations
- Use test database
- Clean up after tests

## Security Standards

### Password Security
- Use BCrypt for hashing
- Minimum password length 8 characters
- Never store plain text passwords

### Input Validation
- Validate all user inputs
- Sanitize inputs
- Use parameterized queries

### API Security
- Implement authentication
- Use HTTPS in production
- Implement rate limiting

---

**Note**: These standards should be followed consistently throughout the project. Regular code reviews should ensure adherence to these standards.
