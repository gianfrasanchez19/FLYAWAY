package com.flyaway.service;

import com.flyaway.dto.LoginRequest;
import com.flyaway.dto.LoginResponse;
import com.flyaway.entity.User;
import com.flyaway.exception.BadRequestException;
import com.flyaway.repository.UserRepository;
import com.flyaway.security.JwtService;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final JwtService jwtService;

    public AuthService(UserRepository userRepository, JwtService jwtService) {
        this.userRepository = userRepository;
        this.jwtService = jwtService;
    }

    public LoginResponse login(LoginRequest request) {
        if (request == null || request.getEmail() == null || request.getEmail().isBlank()
                || request.getPassword() == null || request.getPassword().isBlank()) {
            throw new BadRequestException("Email and password are required");
        }
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new BadRequestException("Invalid credentials"));
        if (!user.getPassword().equals(request.getPassword())) {
            throw new BadRequestException("Invalid credentials");
        }
        return new LoginResponse(jwtService.generateToken(user.getId(), user.getEmail()));
    }
}
