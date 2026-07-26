package com.studyroom.backend.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;

@Getter
public class RegisterRequest {
    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Username is required")
    private String username;

    @NotBlank @Email(message = "Enter a valid email")
    private String email;

    @NotBlank(message = "Mobile number is required")
    @Pattern(regexp = "^[0-9]{10}$", message = "Enter a valid 10-digit mobile number")
    private String mobile;

    @NotBlank @Size(min = 6, message = "Password must be at least 6 characters")
    private String password;
}