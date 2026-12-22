package com.example.employeesystem.Model;


import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class Employee {

    @NotEmpty(message = "ID cannot be empty")
    @Size(min = 3, message = "ID length should be more than 2")
    private String id;

    @NotEmpty(message = "Name cannot be empty")
    @Size(min = 5, message = "Name length should be more than 4")
    @Pattern(regexp = "^[a-zA-Z]+$", message = "Name should be contain only Letter")
    private String name;

    @Email(message = "Email should be valid")
    private String email;

    @Pattern(regexp = "^05\\d{8}$", message = "Phone number should start with 05 and be 10 digits")
    private String phoneNumber;

    @NotNull(message = "Age cannot be empty")
    @Min(value = 26, message = "Age should be more than 25")
    private int age;

    @NotEmpty(message = "Position cannot be empty")
    @Pattern(regexp = "^(supervisor|coordinator)$", message = "Position should be supervisor or coordinator")
    private String position;

    @AssertFalse(message = "onLeave should be false")
    private boolean onLeave;

    @NotNull(message = "Hire Date cannot be empty")
    @PastOrPresent(message = "Hire Date should be present or past")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate hireDate;

    @NotNull(message = "Annual Leave cannot be empty")
    @Positive(message = "Annual Leave should be positive number")
    private int annualLeave;
}
