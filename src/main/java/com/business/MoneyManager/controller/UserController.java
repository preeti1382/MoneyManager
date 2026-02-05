package com.business.MoneyManager.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.business.MoneyManager.dto.AuthResponse;
import com.business.MoneyManager.dto.LoginRequest;
import com.business.MoneyManager.dto.RegisterRequest;
import com.business.MoneyManager.services.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<String> createUser(@Valid @RequestBody RegisterRequest requestBody) {
        userService.registerUser(requestBody.getName(), requestBody.getEmail(), requestBody.getPassword(),
                requestBody.getBusinessName());
        return ResponseEntity.status(HttpStatus.CREATED).body("User registered successfully");
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> userLogin(@Valid @RequestBody LoginRequest requestBody) {
        String token = userService.userLogin(requestBody.getEmail(), requestBody.getPassword());
        return ResponseEntity.ok(new AuthResponse(token));
    }
}
