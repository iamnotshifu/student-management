package com.school.service;

import com.school.model.Student;
import com.school.repository.StudentRepository;
import com.school.exception.DuplicateEmailException;
import com.school.exception.StudentNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    /**
     * Add a new student
     * Business Logic:
     * - Validate age > 15
     * - Check for duplicate email
     */
    public Student addStudent(Student student) {
        // Validation: Age must be greater than 15
        if (student.getAge() <= 15) {
            throw new IllegalArgumentException("You must be 15 and above");
        }

        // Business Logic: Prevent duplicate email
        Optional<Student> existingStudent = studentRepository.findByEmail(student.getEmail());
        if (existingStudent.isPresent()) {
            throw new DuplicateEmailException("Email '" + student.getEmail() + "' is already registered");
        }

        // Save student if all validations pass
        return studentRepository.save(student);
    }

    /**
     * Search students by keyword (name or email)
     * Business Logic:
     * - If keyword is empty, return all students
     * - Otherwise, search by name or email containing the keyword (case-insensitive)
     */
    public Page<Student> searchStudents(String keyword, Pageable pageable) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return studentRepository.findAll(pageable);
        }
        String searchTerm = keyword.trim();
        return studentRepository.findByNameContainingIgnoreCaseOrEmailContainingIgnoreCase(
                searchTerm, searchTerm, pageable);
    }

    /**
     * Get all students
     */
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    /**
     * Get student by ID
     */
    public Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student with ID " + id + " not found"));
    }

    /**
     * Update student details
     * Business Logic:
     * - Validate age > 15
     * - Check if email is changed to a duplicate
     */
    public Student updateStudent(Long id, Student studentDetails) {
        // First check if student exists
        Student existingStudent = studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student with ID " + id + " not found"));

        // Validation: Age must be greater than 15
        if (studentDetails.getAge() <= 15) {
            throw new IllegalArgumentException("You must be 15 and above");
        }

        // Business Logic: Check for duplicate email (if email is being changed)
        if (!existingStudent.getEmail().equals(studentDetails.getEmail())) {
            Optional<Student> duplicateEmail = studentRepository.findByEmail(studentDetails.getEmail());
            if (duplicateEmail.isPresent()) {
                throw new DuplicateEmailException("Email '" + studentDetails.getEmail() + "' is already in use");
            }
        }

        // Update fields
        existingStudent.setName(studentDetails.getName());
        existingStudent.setEmail(studentDetails.getEmail());
        existingStudent.setAge(studentDetails.getAge());
        existingStudent.setPhone(studentDetails.getPhone());
        existingStudent.setAddress(studentDetails.getAddress());

        return studentRepository.save(existingStudent);
    }

    /**
     * Delete a student
     */
    public void deleteStudent(Long id) {
        // Check if student exists before deleting
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student with ID " + id + " not found"));

        studentRepository.delete(student);
    }

    /**
     * Check if email exists
     */
    public boolean emailExists(String email) {
        return studentRepository.findByEmail(email).isPresent();
    }
}
