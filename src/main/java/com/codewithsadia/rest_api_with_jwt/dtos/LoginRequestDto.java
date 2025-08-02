package com.codewithsadia.rest_api_with_jwt.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class LoginRequestDto {
    @NotBlank(message = "email required")
    private String email;

    @NotNull(message = "Password Required")
    private String password;
}

