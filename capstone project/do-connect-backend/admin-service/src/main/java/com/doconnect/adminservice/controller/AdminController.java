package com.doconnect.adminservice.controller;

import com.doconnect.adminservice.dto.AdminAuthResponse;
import com.doconnect.adminservice.dto.AdminLoginRequest;
import com.doconnect.adminservice.dto.AdminRegisterRequest;
import com.doconnect.adminservice.dto.AdminResponse;
import com.doconnect.adminservice.service.AdminService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admins")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @PostMapping("/register")
    public AdminResponse register(@Valid @RequestBody AdminRegisterRequest request) {
        return adminService.register(request);
    }

    @PostMapping("/login")
    public AdminAuthResponse login(@Valid @RequestBody AdminLoginRequest request) {
        return adminService.login(request);
    }

    @PostMapping("/logout")
    public String logout() {
        return "Admin logged out successfully. Please remove token from client side.";
    }

    @GetMapping
    public List<AdminResponse> getAllAdmins() {
        return adminService.getAllAdmins();
    }

    @GetMapping("/{id}")
    public AdminResponse getAdminById(@PathVariable Long id) {
        return adminService.getAdminById(id);
    }

    @PutMapping("/{id}")
    public AdminResponse updateAdmin(@PathVariable Long id, @Valid @RequestBody AdminRegisterRequest request) {
        return adminService.updateAdmin(id, request);
    }

    @PutMapping("/{id}/activate")
    public AdminResponse activateAdmin(@PathVariable Long id) {
        return adminService.activateAdmin(id);
    }

    @DeleteMapping("/{id}")
    public AdminResponse deactivateAdmin(@PathVariable Long id) {
        return adminService.deactivateAdmin(id);
    }
}
