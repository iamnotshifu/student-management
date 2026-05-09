package com.school.exception;

/**
 * Thrown when a student with given ID is not found
 */
public class StudentNotFoundException extends RuntimeException {
    public StudentNotFoundException(String message) {
        super(message);
    }
}
