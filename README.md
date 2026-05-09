
# Student Management System

A simple and clean **Spring Boot** web application for managing students with CRUD operations.

## Features

- Add new students
- View all students
- Update student information
- Delete students
- Input validation
- Custom exception handling
- Responsive UI with Thymeleaf
- REST API support

## Technologies Used

- **Backend**: Java 17+, Spring Boot 3
- **Build Tool**: Maven
- **Database**: MySQL (configurable)
- **Template Engine**: Thymeleaf
- **Architecture**: MVC Pattern

## Project Structure

```bash
src/main/java/com/school/
├── controller/
│   ├── StudentController.java          # REST API
│   └── StudentWebController.java       # Web MVC
├── model/
│   └── Student.java
├── repository/
│   └── StudentRepository.java
├── service/
│   └── StudentService.java
├── exception/
│   ├── StudentNotFoundException.java
│   ├── DuplicateEmailException.java
│   └── GlobalExceptionHandler.java
└── StudentManagementApplication.java
```

## How to Run Locally

### Prerequisites

- JDK 17 or higher
- Maven
- MySQL Server

### Steps

1. **Clone the repository**

   ```bash
   git clone <your-repo-url>
   cd student-management
   ```

2. **Configure Database**
   Update `src/main/resources/application.properties`:

   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/student_db
   spring.datasource.username=root
   spring.datasource.password=yourpassword

   spring.jpa.hibernate.ddl-auto=update
   spring.jpa.show-sql=true
   ```

3. **Create Database**

   ```sql
   CREATE DATABASE student_db;
   ```

4. **Run the application**

   ```bash
   mvn spring-boot:run
   ```

5. Open your browser and go to:
   **<http://localhost:8080>**

## API Endpoints

| Method | Endpoint              | Description              |
|--------|-----------------------|--------------------------|
| GET    | `/api/students`       | Get all students         |
| GET    | `/api/students/{id}`  | Get student by ID        |
| POST   | `/api/students`       | Create new student       |
| PUT    | `/api/students/{id}`  | Update student           |
| DELETE | `/api/students/{id}`  | Delete student           |

## Web Routes

- `/` or `/students` → List all students
- `/students/new` → Add new student form

## Future Enhancements

- User authentication & authorization
- Pagination and search
- File upload (student photo)
- Email notifications
- Dashboard with statistics

## Contributing

Feel free to fork and submit pull requests.

## License

This project is for educational purposes.

---

**Made with ❤️ using Spring Boot by IAMNOTSHIFU** 
