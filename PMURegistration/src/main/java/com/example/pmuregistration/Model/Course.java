package com.example.pmuregistration.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Course {

    @NotEmpty(message = "Course code cannot be empty")
    @Pattern(regexp = "^[A-Z]{3,4}\\d{4}$", message = "Course code should be like SEN4301")
    private String courseCode;

    @NotEmpty(message = "Title cannot be empty")
    @Size(min = 5, message = "Title length should be more than 4")
    private String title;

    @NotNull(message = "Credit hours cannot be empty")
    @Min(value = 1, message = "Credit hours should be between 1 and 4")
    @Max(value = 4, message = "Credit hours should be between 1 and 4")
    private int creditHours;

    @NotNull(message = "Capacity cannot be empty")
    @Positive(message = "Capacity should be a positive number")
    private int capacity;

    @NotEmpty(message = "Faculty ID cannot be empty")
    private String facultyId;
}