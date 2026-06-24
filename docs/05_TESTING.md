# Health Risk Predictor - Testing Guide

## Testing Strategy

### Unit Testing
- Test individual components in isolation
- Focus on business logic and calculations
- Achieve >80% code coverage

### Integration Testing
- Test API endpoints
- Test database operations
- Test security configurations

### Manual Testing
- Test user flows
- Test edge cases
- Test UI responsiveness

## Unit Tests

### HealthAssessmentServiceTest

Tests the core calculation logic:

```java
@Test
void testCalculateBmi() {
    double bmi = HealthAssessmentService.calculateBmi(70.0, 1.75);
    assertEquals(22.86, bmi, 0.01);
}

@Test
void testCalculateRiskScore() {
    double risk = HealthAssessmentService.calculateRiskScore(30, 22.0, 120, 90.0, 180.0);
    assertTrue(risk < 30);
}

@Test
void testDetermineRiskLevel() {
    String level = HealthAssessmentService.determineRiskLevel(25.0);
    assertEquals("Low", level);
}
```

### Run Unit Tests
```bash
mvn test
```

### Test Coverage Report
```bash
mvn clean test jacoco:report
```

## Integration Tests

### HealthAssessmentControllerTest

Tests the REST API endpoints:

```java
@Test
void testCreateAssessment() throws Exception {
    AssessmentRequest request = new AssessmentRequest();
    request.setAge(30);
    request.setWeight(70.0);
    request.setHeight(1.75);
    request.setSystolicBp(120);
    request.setDiastolicBp(80);
    
    mockMvc.perform(post("/api/assessments")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(request)))
            .andExpect(status().isCreated());
}
```

### Run Integration Tests
```bash
mvn test -Dtest=HealthAssessmentControllerTest
```

## Manual Testing Scenarios

### Test Case 1: User Registration

**Steps:**
1. Navigate to registration page
2. Fill in all required fields
3. Submit the form
4. Verify success message
5. Try to register with same email (should fail)

**Expected Result:**
- User registered successfully
- Error shown for duplicate email

### Test Case 2: User Login

**Steps:**
1. Navigate to login page
2. Enter valid credentials
3. Submit the form
4. Verify dashboard loads

**Expected Result:**
- User logged in successfully
- Dashboard displayed

### Test Case 3: Health Assessment

**Steps:**
1. Login to application
2. Fill in health assessment form
3. Click "Calculate Risk"
4. Verify risk score is calculated
5. Click "Save Assessment"
6. Verify assessment saved

**Expected Result:**
- Risk score calculated correctly
- Assessment saved to database

### Test Case 4: Search Assessments

**Steps:**
1. Navigate to search functionality
2. Enter date filter
3. Enter risk level filter
4. View filtered results

**Expected Result:**
- Only matching assessments displayed

### Test Case 5: Validation

**Steps:**
1. Submit form with invalid data
2. Test edge cases (negative values, extreme values)

**Expected Result:**
- Validation errors shown
- Invalid data rejected

## API Testing with Postman

### Test Registration Endpoint

**POST** http://localhost:8080/api/auth/register

```json
{
    "username": "testuser",
    "email": "test@example.com",
    "password": "password123",
    "firstName": "Test",
    "lastName": "User"
}
```

### Test Assessment Endpoint

**POST** http://localhost:8080/api/assessments

```json
{
    "age": 30,
    "weight": 70.0,
    "height": 1.75,
    "systolicBp": 120,
    "diastolicBp": 80,
    "glucoseLevel": 95.0,
    "cholesterolLevel": 180.0
}
```

### Test Authentication

**GET** http://localhost:8080/api/assessments

Headers:
- Authorization: Basic dGVzdHVzZXI6cGFzc3dvcmQxMjM=

## Performance Testing

### Load Testing with JMeter

1. Create JMeter test plan
2. Add HTTP Request samplers for each endpoint
3. Configure thread group (100 users, 1 minute ramp-up)
4. Add listeners for results
5. Run test and analyze results

### Expected Performance Metrics

- Response time < 2 seconds
- Concurrent users: 1000
- Error rate < 1%
- Database queries < 100ms

## Security Testing

### Test Authentication

1. Try to access protected endpoint without authentication
2. Verify 401 Unauthorized response

### Test Input Validation

1. Try SQL injection in input fields
2. Try XSS attacks
3. Verify inputs are sanitized

### Test Authorization

1. Try to access another user's data
2. Verify access denied

## Test Data

### Sample User Data

| Username | Email | Password |
|----------|-------|----------|
| testuser | test@example.com | password123 |
| admin | admin@example.com | admin123 |

### Sample Assessment Data

| Age | Weight | Height | Systolic BP | Diastolic BP | Risk Level |
|-----|--------|--------|-------------|--------------|------------|
| 25 | 65.0 | 1.70 | 110 | 70 | Low |
| 45 | 85.0 | 1.75 | 140 | 90 | Medium |
| 65 | 95.0 | 1.65 | 160 | 100 | High |

## Continuous Integration

### GitHub Actions Workflow

Create `.github/workflows/ci.yml`:

```yaml
name: CI/CD Pipeline

on:
  push:
    branches: [ main ]
  pull_request:
    branches: [ main ]

jobs:
  build:
    runs-on: ubuntu-latest
    steps:
    - uses: actions/checkout@v3
    - name: Set up JDK 17
      uses: actions/setup-java@v3
      with:
        java-version: '17'
        distribution: 'temurin'
    - name: Build with Maven
      run: mvn clean package
    - name: Run tests
      run: mvn test
```

## Testing Checklist

- [ ] All unit tests pass
- [ ] All integration tests pass
- [ ] API endpoints tested with Postman
- [ ] UI tested on different browsers
- [ ] UI tested on different screen sizes
- [ ] Authentication tested
- [ ] Authorization tested
- [ ] Input validation tested
- [ ] Error handling tested
- [ ] Performance tested
- [ ] Security tested
- [ ] Database operations tested
- [ ] Edge cases tested

---

**Note**: Regular testing should be performed throughout the development lifecycle. Implement automated testing in CI/CD pipeline for continuous quality assurance.
