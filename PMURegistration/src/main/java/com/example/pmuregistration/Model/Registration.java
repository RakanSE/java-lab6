package com.example.pmuregistration.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class Registration {

    @NotEmpty(message = "Registration ID cannot be empty")
    @Pattern(regexp = "^\\d{8}$", message = "Registration ID should be exactly 8 digits")
    private String registrationId;

    @NotEmpty(message = "Student ID cannot be empty")
    private String studentId;

    @NotEmpty(message = "Course code cannot be empty")
    private String courseCode;

    @NotEmpty(message = "Semester cannot be empty")
    @Pattern(regexp = "^(Fall|Spring|Summer) \\d{4}$", message = "Semester should be like Fall 2026")
    private String semester;

    @NotNull(message = "Registration date cannot be empty")
    @PastOrPresent(message = "Registration date should be today or in the past")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate registrationDate;

    @NotEmpty(message = "Status cannot be empty")
    @Pattern(regexp = "^(Registered|Dropped|Waitlisted)$", message = "Status should be Registered or Dropped or Waitlisted")
    private String status;
}