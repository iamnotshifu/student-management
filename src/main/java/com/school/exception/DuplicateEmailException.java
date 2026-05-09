package com.school.exception;

/**
 * Thrown when attempting to add/update a student with a duplicate email
 */
public class DuplicateEmailException extends RuntimeException {
    public DuplicateEmailException(String message) {
        super(message);
    }
}
