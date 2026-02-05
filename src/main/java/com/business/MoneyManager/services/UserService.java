package com.business.MoneyManager.services;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.business.MoneyManager.models.User;
import com.business.MoneyManager.repository.UserRepository;
import com.business.MoneyManager.security.JwtUtil;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil; 
    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    public User registerUser(String name, String email, String password, String businessName) {
        email = email.toLowerCase();
        if (userRepository.existsByEmail(email)) {
            throw new RuntimeException("User already exists with this email!");
        }
        User user = new User();
        user.setName(name);
        user.setBusinessName(businessName);
        user.setPassword(passwordEncoder.encode(password));
        user.setEmail(email);
        return userRepository.save(user);
    }

    public String userLogin(String email, String password) {
        email = email.toLowerCase();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Incorrect Password or Email!"));
        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Incorrect Password or Email!");
        }
        return jwtUtil.generateToken(user.getEmail());
    }

    public User findUserByEmail(String email) {
        return userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found!"));
    }
}
