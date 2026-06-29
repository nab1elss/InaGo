package com.inago.controller;

import com.inago.model.Admin;
import com.inago.model.Destinasi;
import com.inago.service.AdminService;
import com.inago.service.DestinasiService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

// Controller Spring MVC untuk mengelola fungsi panel administratif admin (dashboard, CRUD destinasi)
@Controller
@RequestMapping("/admin")
public class AdminController {

    // Menyambungkan service administrasi untuk proses otentikasi
    @Autowired
    private AdminService adminService;

    // Menyambungkan service destinasi untuk manipulasi data wisata
    @Autowired
    private DestinasiService destinasiService;

    // Halaman login admin. Jika admin sudah login, langsung diarahkan ke dashboard
    @GetMapping("")
    public String loginPage(HttpSession session) {
        if (session.getAttribute("adminId") != null) {
            return "redirect:/admin/dashboard";
        }
        return "admin-login";
    }

    // Proses login admin menggunakan pencocokan email dan password
    @PostMapping("/login")
    public String login(@RequestParam String email, @RequestParam String password, HttpSession session, Model model) {
        Optional<Admin> admin = adminService.authenticate(email, password);
        if (admin.isPresent()) {
            session.setAttribute("adminId", admin.get().getId());
            return "redirect:/admin/dashboard";
        }
        model.addAttribute("error", "Email atau Password salah");
        return "admin-login";
    }

    // Mengakhiri sesi masuk admin dan diarahkan kembali ke halaman login
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/admin";
    }

    // Menampilkan halaman dashboard utama admin yang memuat seluruh destinasi wisata
    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        if (session.getAttribute("adminId") == null) return "redirect:/admin";
        model.addAttribute("destinasiList", destinasiService.getAll());
        return "admin-dashboard";
    }

    // Menampilkan formulir untuk menambahkan destinasi wisata baru
    @GetMapping("/destinasi/create")
    public String createForm(HttpSession session, Model model) {
        if (session.getAttribute("adminId") == null) return "redirect:/admin";
        model.addAttribute("destinasi", new Destinasi());
        return "admin-form";
    }

    // Memproses data input formulir destinasi baru ke database
    @PostMapping("/destinasi/create")
    public String create(@ModelAttribute Destinasi destinasi, HttpSession session) {
        if (session.getAttribute("adminId") == null) return "redirect:/admin";
        destinasiService.save(destinasi);
        return "redirect:/admin/dashboard";
    }

    // Menampilkan formulir edit data destinasi berdasarkan ID yang dipilih
    @GetMapping("/destinasi/{id}/edit")
    public String editForm(@PathVariable Long id, HttpSession session, Model model) {
        if (session.getAttribute("adminId") == null) return "redirect:/admin";
        Destinasi d = destinasiService.getById(id);
        if (d != null) {
            model.addAttribute("destinasi", d);
            return "admin-form";
        }
        return "redirect:/admin/dashboard";
    }

    // Memproses pembaharuan data destinasi yang telah disunting ke database
    @PostMapping("/destinasi/{id}/update")
    public String update(@PathVariable Long id, @ModelAttribute Destinasi destinasi, HttpSession session) {
        if (session.getAttribute("adminId") == null) return "redirect:/admin";
        destinasi.setId(id);
        destinasiService.save(destinasi);
        return "redirect:/admin/dashboard";
    }

    // Memproses penghapusan data destinasi dari database berdasarkan ID
    @PostMapping("/destinasi/{id}/delete")
    public String delete(@PathVariable Long id, HttpSession session) {
        if (session.getAttribute("adminId") == null) return "redirect:/admin";
        destinasiService.delete(id);
        return "redirect:/admin/dashboard";
    }
}
