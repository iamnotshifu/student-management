-- Student Management System Database Schema
-- This will be auto-created by Hibernate, but here's the SQL for reference

CREATE DATABASE IF NOT EXISTS student_management_db;
USE student_management_db;

CREATE TABLE students (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    age INT NOT NULL CHECK (age > 15),
    phone VARCHAR(15) NOT NULL,
    address VARCHAR(255) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Sample queries to test your data:

-- View all students
SELECT * FROM students;

-- View students older than 18
SELECT * FROM students WHERE age > 18;

-- Count total students
SELECT COUNT(*) as total_students FROM students;

-- Sort by age
SELECT * FROM students ORDER BY age DESC;

-- Find student by email
SELECT * FROM students WHERE email = 'john@example.com';
