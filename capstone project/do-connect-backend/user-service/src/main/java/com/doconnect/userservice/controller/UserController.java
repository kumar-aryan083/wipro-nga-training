package com.doconnect.userservice.controller;

import com.doconnect.userservice.dto.AuthResponse;
import com.doconnect.userservice.dto.LoginRequest;
import com.doconnect.userservice.dto.RegisterRequest;
import com.doconnect.userservice.dto.UserResponse;
import com.doconnect.userservice.service.UserService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public UserResponse register(@Valid @RequestBody RegisterRequest request) {
        return userService.register(request);
    }

    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody LoginRequest request) {
        return userService.login(request);
    }

    @PostMapping("/logout")
    public String logout() {
        return "User logged out successfully. Please remove token from client side.";
    }

    @GetMapping
    public List<UserResponse> getAllUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/{id}")
    public UserResponse getUserById(@PathVariable Long id) {
        return userService.getUserById(id);
    }

    @PutMapping("/{id}")
    public UserResponse updateUser(@PathVariable Long id, @Valid @RequestBody RegisterRequest request) {
        return userService.updateUser(id, request);
    }

    @PutMapping("/{id}/activate")
    public UserResponse activateUser(@PathVariable Long id) {
        return userService.activateUser(id);
    }

    @DeleteMapping("/{id}")
    public UserResponse deactivateUser(@PathVariable Long id) {
        return userService.deactivateUser(id);
    }
}
