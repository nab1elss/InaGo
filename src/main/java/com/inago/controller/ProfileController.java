package com.inago.controller;

import com.inago.model.User;
import com.inago.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

// Controller Spring MVC untuk mengelola halaman profil pengguna terdaftar
@Controller
@RequestMapping("/profil")
public class ProfileController {

    @Autowired
    private UserRepository userRepository;

    // Menampilkan halaman profil (memerlukan login)
    @GetMapping("")
    public String showProfile(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login"; // Proteksi: redirect jika belum login
        }
        model.addAttribute("user", user);
        return "profil";
    }

    // Memproses data formulir edit profil dari pengguna
    @PostMapping("/update")
    public String updateProfile(
            @RequestParam String nama,
            @RequestParam String email,
            @RequestParam String noHp,
            @RequestParam(required = false) String password,
            HttpSession session,
            Model model) {
        
        User sessionUser = (User) session.getAttribute("user");
        if (sessionUser == null) {
            return "redirect:/login";
        }

        User dbUser = userRepository.findById(sessionUser.getId()).orElse(null);
        if (dbUser != null) {
            // Validasi email agar tidak ganda dengan pengguna lain
            if (!dbUser.getEmail().equals(email) && userRepository.findByEmail(email).isPresent()) {
                model.addAttribute("error", "Email sudah terdaftar oleh pengguna lain");
                model.addAttribute("user", dbUser);
                return "profil";
            }
            // Validasi nomor HP agar tidak ganda dengan pengguna lain
            if (noHp != null && !noHp.equals(dbUser.getNoHp()) && userRepository.findByNoHp(noHp).isPresent()) {
                model.addAttribute("error", "Nomor HP sudah terdaftar oleh pengguna lain");
                model.addAttribute("user", dbUser);
                return "profil";
            }

            // Perbarui data pengguna
            dbUser.setNama(nama);
            dbUser.setEmail(email);
            dbUser.setNoHp(noHp);
            if (password != null && !password.trim().isEmpty()) {
                dbUser.setPassword(password); // Ganti password jika diisi
            }

            userRepository.save(dbUser); // Simpan perubahan ke database
            session.setAttribute("user", dbUser); // Update user di session browser

            model.addAttribute("success", "Profil berhasil diperbarui!");
            model.addAttribute("user", dbUser);
        }
        return "profil";
    }
}
