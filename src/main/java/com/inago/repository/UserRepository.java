package com.inago.repository;

import com.inago.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

// Repository JPA untuk entitas User. Mengelola pencarian kredensial pengguna terdaftar.
public interface UserRepository extends JpaRepository<User, Long> {
    // Mencari pengguna terdaftar berdasarkan email
    Optional<User> findByEmail(String email);
    // Mencari pengguna terdaftar berdasarkan nomor handphone (No HP)
    Optional<User> findByNoHp(String noHp);
}
