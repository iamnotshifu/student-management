# Student Management System - Setup & Running Guide

## Prerequisites

You need these installed:

- Java 11+
- Maven 3.8+
- MySQL Server
- VS Code with Java extensions

---

## Step 1: Install Maven

### On Windows

1. Download Maven from: <https://maven.apache.org/download.cgi>
2. Extract to a folder (e.g., C:\maven)
3. Add Maven to PATH:
   - Right-click "This PC" → Properties
   - Advanced system settings → Environment Variables
   - New Variable: MAVEN_HOME = C:\maven
   - Edit PATH and add: %MAVEN_HOME%\bin
4. Verify: Open Command Prompt and run: `mvn --version`

### On Mac/Linux

```bash
# Using Homebrew (Mac)
brew install maven

# Verify
mvn --version
```

---

## Step 2: Create MySQL Database

### Option A: Using MySQL Command Line

```bash
# Connect to MySQL
mysql -u root -p

# Create database
CREATE DATABASE student_management_db;

# Verify it was created
SHOW DATABASES;

# Exit
exit;
```

### Option B: Using MySQL Workbench (GUI)

1. Open MySQL Workbench
2. Click "+" button to create new connection
3. Right-click "student_management_db" → Create Schema
4. Name it: student_management_db

---

## Step 3: Configure Database Credentials

Open `src/main/resources/application.properties` and update:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/student_management_db
spring.datasource.username=root
spring.datasource.password=your_mysql_password
```

Replace `your_mysql_password` with your actual MySQL password.

---

## Step 4: Project Structure

After setup, your project should look like this:

```
student-management/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/school/
│       │       ├── StudentManagementApplication.java
│       │       ├── controller/
│       │       │   └── StudentController.java
│       │       ├── service/
│       │       │   └── StudentService.java
│       │       ├── repository/
│       │       │   └── StudentRepository.java
│       │       ├── model/
│       │       │   └── Student.java
│       │       └── exception/
│       │           ├── GlobalExceptionHandler.java
│       │           ├── StudentNotFoundException.java
│       │           └── DuplicateEmailException.java
│       └── resources/
│           └── application.properties
└── pom.xml
```

---

## Step 5: Build the Project

Open Command Prompt/Terminal in the `student-management` folder and run:

```bash
mvn clean install
```

This downloads all dependencies and builds the project.

---

## Step 6: Run the Application

```bash
mvn spring-boot:run
```

You should see:

```
Started StudentManagementApplication in 5.234 seconds
```

The app will run on: **<http://localhost:8080>**

---

## Step 7: Test the API

Use Postman, Insomnia, or curl to test endpoints.

### Create a Student (POST)

```
POST http://localhost:8080/students
Content-Type: application/json

{
    "name": "John Doe",
    "email": "john@example.com",
    "age": 18,
    "phone": "08012345678",
    "address": "123 Main Street, Lagos"
}
```

### Get All Students (GET)

```
GET http://localhost:8080/students
```

### Get Student by ID (GET)

```
GET http://localhost:8080/students/1
```

### Update Student (PUT)

```
PUT http://localhost:8080/students/1
Content-Type: application/json

{
    "name": "Jane Doe",
    "email": "jane@example.com",
    "age": 20,
    "phone": "08087654321",
    "address": "456 Oak Avenue, Lagos"
}
```

### Delete Student (DELETE)

```
DELETE http://localhost:8080/students/1
```

---

## Common Errors & Solutions

### Error: "Connection refused"

- Check MySQL is running
- Verify credentials in application.properties

### Error: "Table doesn't exist"

- Spring will auto-create it. Check application.properties:
- `spring.jpa.hibernate.ddl-auto=update` should be set

### Error: "Duplicate entry for key"

- The system prevents duplicate emails automatically

### Error: "Maven command not found"

- Maven isn't in PATH. Re-check Step 1.

---

## Key Concepts Explained

### MVC Architecture

- **Model (Student.java)**: Data representation
- **View (REST JSON)**: API responses
- **Controller (StudentController.java)**: Handles requests

### Service Layer

- Contains business logic
- Validates data
- Prevents duplicate emails
- Checks age > 15

### Repository Pattern

- Abstracts database operations
- Spring Data JPA handles queries

### Exception Handling

- GlobalExceptionHandler catches all errors
- Returns formatted error messages
- Proper HTTP status codes

### JPA Annotations

- `@Entity`: Maps class to database table
- `@Id`: Primary key
- `@GeneratedValue`: Auto-increment ID
- `@Valid`: Validates input data

---

## Troubleshooting Checklist

- [ ] Java installed? (`java -version`)
- [ ] Maven installed? (`mvn --version`)
- [ ] MySQL running? (Check Services on Windows)
- [ ] Database created? (`CREATE DATABASE student_management_db`)
- [ ] Credentials correct in application.properties?
- [ ] All files in correct packages?
- [ ] Port 8080 not in use?

---

## Next Steps

1. Test all endpoints in Postman
2. Try invalid inputs (age < 16, duplicate emails)
3. Check MySQL to see if data is saved
4. Explore logging output in console

Good luck! 🚀
