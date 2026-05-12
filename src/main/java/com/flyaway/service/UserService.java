package com.flyaway.service;

import com.flyaway.entity.User;
import com.flyaway.exception.BadRequestException;
import com.flyaway.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User register(User user) {
        if (user == null || isBlank(user.getFirstName()) || isBlank(user.getLastName())
                || isBlank(user.getEmail()) || isBlank(user.getPassword())) {
            throw new BadRequestException("Mandatory user fields are required");
        }
        if (!user.getEmail().matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            throw new BadRequestException("Invalid email");
        }
        if (!user.getFirstName().matches(".*[A-Z].*")) {
            throw new BadRequestException("First name must contain uppercase letter");
        }
        if (!user.getLastName().matches(".*[A-Z].*")) {
            throw new BadRequestException("Last name must contain uppercase letter");
        }
        if (user.getPassword().length() < 8 || !user.getPassword().matches(".*[A-Za-z].*") || !user.getPassword().matches(".*[0-9].*")) {
            throw new BadRequestException("Invalid password");
        }
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new BadRequestException("Email already exists");
        }
        return userRepository.save(user);
    }

    public User getById(Long id) {
        return userRepository.findById(id).orElseThrow(() -> new BadRequestException("User not found"));
    }

    public void deleteAll() {
        userRepository.deleteAll();
    }

    private boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}
