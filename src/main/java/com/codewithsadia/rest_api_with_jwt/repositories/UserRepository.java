package com.codewithsadia.rest_api_with_jwt.repositories;

import com.codewithsadia.rest_api_with_jwt.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    boolean existsByEmail(String email);

    Optional<User> findByEmail(String email);
}
