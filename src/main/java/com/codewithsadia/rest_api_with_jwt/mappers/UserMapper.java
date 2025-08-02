package com.codewithsadia.rest_api_with_jwt.mappers;

import com.codewithsadia.rest_api_with_jwt.dtos.RegisterUserRequest;
import com.codewithsadia.rest_api_with_jwt.dtos.UpdateUserRequest;
import com.codewithsadia.rest_api_with_jwt.dtos.UserDto;
import com.codewithsadia.rest_api_with_jwt.entities.User;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserDto toDto(User user);

    User toEntity(RegisterUserRequest userDto);

    void update(UpdateUserRequest request, @MappingTarget User user);
}
