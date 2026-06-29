package com.inago.repository;

import com.inago.model.Admin;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

// Repository JpaRepository untuk entitas Admin. Menyediakan operasi CRUD standar.
public interface AdminRepository extends JpaRepository<Admin, Long> {
    // Query method otomatis untuk mencari data Admin berdasarkan email
    Optional<Admin> findByEmail(String email);
}
