package com.inago.service;

import com.inago.model.Admin;
import com.inago.repository.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;

// Service class untuk mengelola logika bisnis administrasi dan keamanan
@Service
public class AdminService {
    @Autowired
    private AdminRepository adminRepository;

    // Logika bisnis untuk melakukan otentikasi login admin
    public Optional<Admin> authenticate(String email, String password) {
        Optional<Admin> admin = adminRepository.findByEmail(email);
        // Membandingkan kecocokan email dan password polos
        if (admin.isPresent() && admin.get().getPassword().equals(password)) {
            return admin;
        }
        return Optional.empty();
    }
}
