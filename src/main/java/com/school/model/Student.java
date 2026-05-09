package com.school.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Table(name = "students")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name cannot be empty")
    @Column(nullable = false, length = 100)
    private String name;

    @NotBlank(message = "Email cannot be empty")
    @Email(message = "Email should be valid")
    @Column(nullable = false, unique = true)
    private String email;

    @NotNull(message = "Age cannot be null")
    @Min(value = 16, message = "You must be 15 and above")
    @Column(nullable = false)
    private Integer age;

    @NotBlank(message = "Phone cannot be empty")
    @Column(nullable = false, length = 15)
    private String phone;

    @NotBlank(message = "Address cannot be empty")
    @Column(nullable = false)
    private String address;

    @Column(name = "created_at")
    private java.time.LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = java.time.LocalDateTime.now();
    }
}
