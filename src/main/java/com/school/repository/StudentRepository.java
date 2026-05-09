package com.school.repository;

import com.school.model.Student;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    
    /**
     * Find student by email
     * Used to check for duplicate emails before adding/updating
     */
    Optional<Student> findByEmail(String email);
    
    /**
     * Check if email exists by another student (for updates)
     */
    boolean existsByEmailAndIdNot(String email, Long id);

    /**
    * Search students by name or email (case-insensitive)
    * This will be used for the search functionality in both API and Web
    */
    Page<Student> findByNameContainingIgnoreCaseOrEmailContainingIgnoreCase(
        String name, String email, Pageable pageable);

}
