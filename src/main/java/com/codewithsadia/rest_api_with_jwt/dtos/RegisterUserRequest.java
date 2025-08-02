package com.codewithsadia.rest_api_with_jwt.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RegisterUserRequest {
    @NotBlank(message = "Name is required")
    @Size(min = 3,max = 25, message = "Name Length must be between 3 and 25")
    private String name;

    @Email(message = "Email must be Valid")
    @NotBlank(message = "Email is required")
    private String email;

    @Size(min=5, max = 25, message = "Password Length must be between 5 and 25")
    @NotBlank(message = "Password is required")
    private String password;
}

