package com.example.pmuregistration.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Student {

    @NotEmpty(message = "Student ID cannot be empty")
    @Pattern(regexp = "^\\d{9}$", message = "Student ID should be exactly 9 digits")
    private String studentId;

    @NotEmpty(message = "Name cannot be empty")
    @Size(min = 4, message = "Name length should be more than 3")
    @Pattern(regexp = "^[a-zA-Z ]+$", message = "Name should contain only letters")
    private String name;

    @NotEmpty(message = "Email cannot be empty")
    @Pattern(regexp = "^[a-zA-Z0-9._]+@pmu\\.edu\\.sa$", message = "Email should be a PMU email")
    private String email;

    @NotEmpty(message = "Password cannot be empty")
    @Size(min = 8, message = "Password length should be at least 8")
    private String password;

    @Pattern(regexp = "^05\\d{8}$", message = "Phone number should start with 05 and be 10 digits")
    private String phoneNumber;

    @NotEmpty(message = "Major cannot be empty")
    private String major;

    @NotNull(message = "GPA cannot be empty")
    @Min(value = 0, message = "GPA should be between 0 and 4")
    @Max(value = 4, message = "GPA should be between 0 and 4")
    private double gpa;
}