package com.doconnect.adminservice.service;

import com.doconnect.adminservice.dto.AdminAuthResponse;
import com.doconnect.adminservice.dto.AdminLoginRequest;
import com.doconnect.adminservice.dto.AdminRegisterRequest;
import com.doconnect.adminservice.dto.AdminResponse;
import com.doconnect.adminservice.entity.Admin;
import com.doconnect.adminservice.exception.ResourceNotFoundException;
import com.doconnect.adminservice.repository.AdminRepository;
import com.doconnect.adminservice.security.JwtService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminService {

    private final AdminRepository adminRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AdminService(AdminRepository adminRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.adminRepository = adminRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public AdminResponse register(AdminRegisterRequest request) {
        if (adminRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Admin email already registered");
        }

        Admin admin = new Admin();
        admin.setName(request.getName());
        admin.setEmail(request.getEmail());
        admin.setPassword(passwordEncoder.encode(request.getPassword()));
        admin.setRole("ADMIN");
        admin.setActive(true);

        Admin savedAdmin = adminRepository.save(admin);
        return mapToResponse(savedAdmin);
    }

    public AdminAuthResponse login(AdminLoginRequest request) {
        Admin admin = adminRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid email or password"));

        if (!admin.isActive()) {
            throw new RuntimeException("Admin account is deactivated");
        }

        if (!passwordEncoder.matches(request.getPassword(), admin.getPassword())) {
            throw new RuntimeException("Invalid email or password");
        }

        String token = jwtService.generateToken(admin.getEmail(), admin.getRole());
        return new AdminAuthResponse(token, admin.getEmail(), admin.getRole());
    }

    public List<AdminResponse> getAllAdmins() {
        return adminRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public AdminResponse getAdminById(Long id) {
        Admin admin = findAdminEntityById(id);
        return mapToResponse(admin);
    }

    public AdminResponse updateAdmin(Long id, AdminRegisterRequest request) {
        Admin admin = findAdminEntityById(id);

        admin.setName(request.getName());
        admin.setEmail(request.getEmail());

        if (request.getPassword() != null && !request.getPassword().isBlank()) {
            admin.setPassword(passwordEncoder.encode(request.getPassword()));
        }

        Admin updatedAdmin = adminRepository.save(admin);
        return mapToResponse(updatedAdmin);
    }

    public AdminResponse deactivateAdmin(Long id) {
        Admin admin = findAdminEntityById(id);
        admin.setActive(false);

        Admin updatedAdmin = adminRepository.save(admin);
        return mapToResponse(updatedAdmin);
    }

    public AdminResponse activateAdmin(Long id) {
        Admin admin = findAdminEntityById(id);
        admin.setActive(true);

        Admin updatedAdmin = adminRepository.save(admin);
        return mapToResponse(updatedAdmin);
    }

    private Admin findAdminEntityById(Long id) {
        return adminRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Admin not found with id: " + id));
    }

    private AdminResponse mapToResponse(Admin admin) {
        return new AdminResponse(
                admin.getId(),
                admin.getName(),
                admin.getEmail(),
                admin.getRole(),
                admin.isActive(),
                admin.getCreatedAt()
        );
    }
}
