# Student Management System - Complete Documentation

## What You've Built

A **Spring Boot REST API** for managing students with:
- CRUD operations (Create, Read, Update, Delete)
- Input validation
- Business logic enforcement
- Error handling
- MySQL database integration

---

## Architecture Overview

```
HTTP Request
    ↓
StudentController (Handles requests)
    ↓
StudentService (Business Logic)
    ↓
StudentRepository (Database queries)
    ↓
MySQL Database (Stores data)
```

---

## Complete API Reference

### 1. Add Student
**Endpoint:** `POST /students`

**Request Body:**
```json
{
    "name": "John Doe",
    "email": "john@example.com",
    "age": 18,
    "phone": "08012345678",
    "address": "123 Main Street, Lagos"
}
```

**Success Response (201 Created):**
```json
{
    "message": "Student added successfully",
    "data": {
        "id": 1,
        "name": "John Doe",
        "email": "john@example.com",
        "age": 18,
        "phone": "08012345678",
        "address": "123 Main Street, Lagos",
        "createdAt": "2024-01-15T10:30:00"
    }
}
```

**Error Response (400 Bad Request):**
```json
{
    "error": "Email 'john@example.com' is already registered"
}
```

**Validations:**
- ✓ Name cannot be empty
- ✓ Email must be valid format and unique
- ✓ Age must be > 15
- ✓ Phone cannot be empty
- ✓ Address cannot be empty

---

### 2. Get All Students
**Endpoint:** `GET /students`

**Success Response (200 OK):**
```json
{
    "message": "All students retrieved successfully",
    "count": 3,
    "data": [
        {
            "id": 1,
            "name": "John Doe",
            "email": "john@example.com",
            "age": 18,
            "phone": "08012345678",
            "address": "123 Main Street, Lagos",
            "createdAt": "2024-01-15T10:30:00"
        },
        {
            "id": 2,
            "name": "Jane Smith",
            "email": "jane@example.com",
            "age": 19,
            "phone": "08087654321",
            "address": "456 Oak Avenue, Lagos",
            "createdAt": "2024-01-15T10:35:00"
        }
    ]
}
```

---

### 3. Get Student by ID
**Endpoint:** `GET /students/{id}`

**Example:** `GET /students/1`

**Success Response (200 OK):**
```json
{
    "message": "Student retrieved successfully",
    "data": {
        "id": 1,
        "name": "John Doe",
        "email": "john@example.com",
        "age": 18,
        "phone": "08012345678",
        "address": "123 Main Street, Lagos",
        "createdAt": "2024-01-15T10:30:00"
    }
}
```

**Error Response (404 Not Found):**
```json
{
    "error": "Student with ID 999 not found"
}
```

---

### 4. Update Student
**Endpoint:** `PUT /students/{id}`

**Example:** `PUT /students/1`

**Request Body:**
```json
{
    "name": "John Updated",
    "email": "john.new@example.com",
    "age": 19,
    "phone": "08099999999",
    "address": "999 New Street, Abuja"
}
```

**Success Response (200 OK):**
```json
{
    "message": "Student updated successfully",
    "data": {
        "id": 1,
        "name": "John Updated",
        "email": "john.new@example.com",
        "age": 19,
        "phone": "08099999999",
        "address": "999 New Street, Abuja",
        "createdAt": "2024-01-15T10:30:00"
    }
}
```

**Error Response (400 Bad Request - Age validation):**
```json
{
    "error": "You must be 15 and above"
}
```

**Error Response (400 Bad Request - Duplicate email):**
```json
{
    "error": "Email 'jane@example.com' is already in use"
}
```

---

### 5. Delete Student
**Endpoint:** `DELETE /students/{id}`

**Example:** `DELETE /students/1`

**Success Response (200 OK):**
```json
{
    "message": "Student deleted successfully"
}
```

**Error Response (404 Not Found):**
```json
{
    "error": "Student with ID 999 not found"
}
```

---

## Business Logic Rules

### Age Validation
```
Rule: Age must be > 15
✓ age = 16: Valid
✗ age = 15: Invalid (throws IllegalArgumentException)
✗ age = 10: Invalid (throws IllegalArgumentException)
```

### Email Uniqueness
```
Rule: No duplicate emails allowed
✓ Adding student with new email: Success
✗ Adding student with existing email: DuplicateEmailException
✗ Updating student to existing email: DuplicateEmailException
```

### Input Validation
All fields are required and validated:
- Name: @NotBlank
- Email: @NotBlank + @Email format
- Age: @NotNull + @Min(16)
- Phone: @NotBlank
- Address: @NotBlank

---

## File Structure Explanation

### Model Layer
**Student.java**
- JPA Entity representing student data
- Annotations: @Entity, @Table, @Id, @GeneratedValue
- Validation annotations: @NotBlank, @Email, @Min

### Repository Layer
**StudentRepository.java**
- Extends JpaRepository<Student, Long>
- Methods:
  - findByEmail(): Check for duplicate emails
  - existsByEmailAndIdNot(): Check if email changed to duplicate

### Service Layer
**StudentService.java**
- Contains all business logic
- addStudent(): Add with validation
- getAllStudents(): Retrieve all
- getStudentById(): Retrieve one
- updateStudent(): Update with validation
- deleteStudent(): Delete safely
- emailExists(): Helper method

### Controller Layer
**StudentController.java**
- REST endpoints
- Request/response handling
- Exception handling
- HTTP status codes

### Exception Handling
**GlobalExceptionHandler.java**
- Centralized error handling
- Formats all exceptions
- Returns consistent error messages
- Proper HTTP status codes

---

## Testing Scenarios

### Scenario 1: Add valid student
```
POST /students
Body: { "name": "Test User", "email": "test@example.com", "age": 18, "phone": "08012345678", "address": "Test Address" }
Expected: 201 Created with student data
```

### Scenario 2: Try to add student with age < 16
```
POST /students
Body: { "name": "Minor", "email": "minor@example.com", "age": 15, "phone": "08012345678", "address": "Test Address" }
Expected: 400 Bad Request - "You must be 15 and above"
```

### Scenario 3: Try to add duplicate email
```
POST /students (first time)
Body: { "name": "User1", "email": "duplicate@example.com", "age": 18, "phone": "08012345678", "address": "Test" }
Expected: 201 Created

POST /students (second time, same email)
Body: { "name": "User2", "email": "duplicate@example.com", "age": 20, "phone": "08087654321", "address": "Test2" }
Expected: 400 Bad Request - "Email is already registered"
```

### Scenario 4: Get non-existent student
```
GET /students/999
Expected: 404 Not Found - "Student with ID 999 not found"
```

---

## Exception Handling Summary

| Exception | HTTP Status | When Thrown |
|-----------|------------|-------------|
| StudentNotFoundException | 404 | Student ID doesn't exist |
| DuplicateEmailException | 400 | Email already in use |
| IllegalArgumentException | 400 | Age validation fails |
| MethodArgumentNotValidException | 400 | Field validation fails |
| Generic Exception | 500 | Unexpected errors |

---

## Key Technologies Used

| Technology | Purpose |
|-----------|---------|
| Spring Boot | Framework |
| Spring Data JPA | Database ORM |
| Hibernate | JPA Implementation |
| MySQL | Database |
| Lombok | Reduces boilerplate |
| Validation API | Input validation |

---

## Performance Considerations

- JpaRepository uses indexed queries (by default on ID)
- Custom query for email lookup using Optional (efficient)
- Database constraints at MySQL level (UNIQUE, CHECK)
- Transaction management automatic with @Service

---

## Security Notes (For Production)

- Passwords should be hashed
- API should have authentication (JWT, OAuth2)
- SQL injection is prevented by parameterized queries
- Input validation prevents malicious data
- Consider adding rate limiting

---

## Next Steps

1. Test all endpoints thoroughly
2. Check MySQL database to verify data persistence
3. Try edge cases (empty fields, invalid formats)
4. Review logs for understanding request flow
5. Scale to add more features (roles, courses, grades, etc.)

Good luck with your assignment! 🎓
