package com.inago.controller;

import com.inago.model.Destinasi;
import com.inago.model.Rating;
import com.inago.repository.RatingRepository;
import com.inago.service.DestinasiService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

// Controller Spring MVC untuk mengelola navigasi halaman beranda (landing page) dan halaman informasi umum
@Controller
public class HomeController {
    // Dependency injection untuk memanggil data destinasi
    @Autowired
    private DestinasiService destinasiService;
    
    @Autowired
    private RatingRepository ratingRepository;

    // Menampilkan halaman utama (landing page) dengan daftar tempat wisata terpopuler
    @GetMapping("/")
    public String index(Model model) {
        List<Destinasi> destinasiList = destinasiService.getAll();
        List<Destinasi> topDestinations = destinasiService.getTopDestinations(); // Mengambil destinasi dengan rating tertinggi
        
        model.addAttribute("destinasiList", destinasiList);
        model.addAttribute("topDestinations", topDestinations);
        
        return "landing";
    }

    // Menampilkan halaman Kebijakan Privasi
    @GetMapping("/kebijakan-privasi")
    public String kebijakanPrivasi() {
        return "kebijakan-privasi";
    }

    // Menampilkan halaman Syarat dan Ketentuan
    @GetMapping("/syarat-ketentuan")
    public String syaratKetentuan() {
        return "syarat-ketentuan";
    }

}
