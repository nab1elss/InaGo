package com.inago.controller;

import com.inago.model.User;
import com.inago.repository.UserRepository;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

// Controller Spring MVC untuk menangani proses autentikasi (login, register, logout, login Google)
@Controller
public class AuthController {
    // Repository untuk mengakses dan mengelola data pengguna di database
    @Autowired
    private UserRepository userRepo;

    // Menampilkan halaman formulir login dengan parameter opsional redirect
    @GetMapping("/login")
    public String loginForm(@RequestParam(required = false) String redirect, Model model) {
        model.addAttribute("redirect", redirect);
        return "login";
    }

    // Memproses form login user menggunakan Email atau Nomor HP, dan mencocokkan password
    @PostMapping("/login")
    public String login(@RequestParam String loginId, 
                        @RequestParam String password, 
                        @RequestParam(required = false) String redirect,
                        HttpSession session, 
                        Model model) {
        User user = userRepo.findByEmail(loginId).orElse(null);
        if (user == null)
            user = userRepo.findByNoHp(loginId).orElse(null);
        
        // Memverifikasi apakah user ada dan passwordnya sesuai
        if (user != null && user.getPassword().equals(password)) {
            session.setAttribute("user", user); // Menyimpan objek user dalam session
            if (redirect != null && !redirect.isEmpty()) {
                return "redirect:" + redirect;
            }
            return "redirect:/";
        }
        model.addAttribute("error", "Email/No HP atau password salah");
        model.addAttribute("redirect", redirect);
        return "login";
    }

    // Simulasi login menggunakan akun Google. Jika user belum ada, sistem akan otomatis membuatnya
    @GetMapping("/login/google")
    public String loginGoogle(@RequestParam(required = false) String redirect, HttpSession session) {
        User googleUser = userRepo.findByEmail("googleuser@gmail.com").orElse(null);
        if (googleUser == null) {
            googleUser = new User();
            googleUser.setNama("Google User");
            googleUser.setEmail("googleuser@gmail.com");
            googleUser.setPassword("google123");
            googleUser.setNoHp("081234567890");
            googleUser.setRole("USER");
            userRepo.save(googleUser);
        }
        session.setAttribute("user", googleUser);
        if (redirect != null && !redirect.isEmpty()) {
            return "redirect:" + redirect;
        }
        return "redirect:/destinasi";
    }

    // Menampilkan halaman formulir pendaftaran akun baru
    @GetMapping("/register")
    public String registerForm() {
        return "register";
    }

    // Memproses data formulir pendaftaran dan memvalidasi keunikan email/nomor HP
    @PostMapping("/register")
    public String register(@ModelAttribute User user, Model model) {
        if (userRepo.findByEmail(user.getEmail()).isPresent()) {
            model.addAttribute("error", "Email sudah terdaftar");
            return "register";
        }
        if (user.getNoHp() != null && userRepo.findByNoHp(user.getNoHp()).isPresent()) {
            model.addAttribute("error", "Nomor HP sudah terdaftar");
            return "register";
        }
        userRepo.save(user); // Menyimpan data user baru ke database
        return "redirect:/login";
    }

    // Menghapus session saat ini untuk logout dan mengarahkan kembali ke homepage
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }
}
