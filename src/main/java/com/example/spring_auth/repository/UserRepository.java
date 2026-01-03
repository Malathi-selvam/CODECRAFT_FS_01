package com.example.spring_auth.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.spring_auth.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsername(String username);
}
