package com.flyaway.controller;

import com.flyaway.dto.NewIdDTO;
import com.flyaway.entity.User;
import com.flyaway.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<NewIdDTO> register(@RequestBody User user) {
        User saved = userService.register(user);
        return ResponseEntity.status(201).body(new NewIdDTO(saved.getId().toString()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUser(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getById(id));
    }
}
