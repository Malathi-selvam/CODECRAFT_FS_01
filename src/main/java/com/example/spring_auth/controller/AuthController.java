package com.example.spring_auth.controller;

import com.example.spring_auth.entity.User;
import com.example.spring_auth.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
public class AuthController {

    @Autowired
    private UserRepository repo;

    @Autowired
    private BCryptPasswordEncoder encoder;

    @PostMapping("/register")
    public String register(@RequestBody User user) {
        user.setPassword(encoder.encode(user.getPassword()));
        repo.save(user);
        return "User Registered Successfully";
    }

    @GetMapping("/dashboard")
    public String dashboard() {
        return "Welcome! You accessed a protected page.";
    }
}

