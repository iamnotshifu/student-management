package com.school.controller;

import com.school.model.Student;
import com.school.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/students")
@CrossOrigin(origins = "*")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping
    public ResponseEntity<?> addStudent(@Valid @RequestBody Student student) {
        try {
            Student savedStudent = studentService.addStudent(student);
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Student added successfully");
            response.put("data", savedStudent);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
        }
    }

    @GetMapping
    public ResponseEntity<?> getAllStudents() {
        List<Student> students = studentService.getAllStudents();
        Map<String, Object> response = new HashMap<>();
        response.put("message", "All students retrieved successfully");
        response.put("count", students.size());
        response.put("data", students);
        return ResponseEntity.ok(response);
    }

    /**
     * Search students by name or email with pagination
     * Example: /api/v1/students/search?keyword=john&page=0&size=5
     * 
     * This endpoint will return a paginated list of students whose name or email contains the keyword (case-insensitive).
     * If no keyword is provided, it will return all students paginated.
     * The response will include metadata about the pagination and the search keyword used.
     * This will be useful for both API consumers and the web interface to implement search functionality efficiently.
     * Note: The actual search logic is implemented in the StudentService, which will use the StudentRepository's custom query method to perform the search at the database level for better performance.
     * 
     */
    @GetMapping("/search")
    public ResponseEntity<?> searchStudents(
            @RequestParam(required = false) String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());

        Page<Student> studentsPage = studentService.searchStudents(keyword, pageable);

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Search completed successfully");
        response.put("keyword", keyword != null ? keyword : "All students");
        response.put("page", studentsPage.getNumber());
        response.put("size", studentsPage.getSize());
        response.put("totalElements", studentsPage.getTotalElements());
        response.put("totalPages", studentsPage.getTotalPages());
        response.put("data", studentsPage.getContent());

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getStudentById(@PathVariable Long id) {
        try {
            Student student = studentService.getStudentById(id);
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Student retrieved successfully");
            response.put("data", student);
            return ResponseEntity.ok(response);
        } catch (com.school.exception.StudentNotFoundException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateStudent(@PathVariable Long id, @Valid @RequestBody Student studentDetails) {
        try {
            Student updatedStudent = studentService.updateStudent(id, studentDetails);
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Student updated successfully");
            response.put("data", updatedStudent);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable Long id) {
        try {
            studentService.deleteStudent(id);
            Map<String, String> response = new HashMap<>();
            response.put("message", "Student deleted successfully");
            return ResponseEntity.ok(response);
        } catch (com.school.exception.StudentNotFoundException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
        }
    }
}