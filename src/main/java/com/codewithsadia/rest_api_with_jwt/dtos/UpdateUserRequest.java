package com.codewithsadia.rest_api_with_jwt.dtos;

import lombok.Data;

@Data
public class UpdateUserRequest {
    public String name;
    public String email;
}

