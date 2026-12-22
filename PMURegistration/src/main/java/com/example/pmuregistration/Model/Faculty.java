package com.example.pmuregistration.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Faculty {

    @NotEmpty(message = "Faculty ID cannot be empty")
    @Pattern(regexp = "^\\d{6}$", message = "Faculty ID should be exactly 6 digits")
    private String facultyId;

    @NotEmpty(message = "Name cannot be empty")
    @Size(min = 4, message = "Name length should be more than 3")
    @Pattern(regexp = "^[a-zA-Z .]+$", message = "Name should contain only letters")
    private String name;

    @NotEmpty(message = "Email cannot be empty")
    @Pattern(regexp = "^[a-zA-Z0-9._]+@pmu\\.edu\\.sa$", message = "Email should be a PMU email")
    private String email;

    @NotEmpty(message = "Department cannot be empty")
    private String department;

    @NotEmpty(message = "Position cannot be empty")
    @Pattern(regexp = "^(Professor|Assistant Professor|Lecturer)$", message = "Position should be Professor or Assistant Professor or Lecturer")
    private String position;
}