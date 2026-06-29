package com.inago.controller;

import com.inago.model.Destinasi;
import com.inago.model.Rating;
import com.inago.model.User;
import com.inago.repository.RatingRepository;
import com.inago.service.DestinasiService;
import com.inago.service.RatingService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import java.time.LocalDateTime;
import java.util.List;

// Controller Spring MVC untuk menangani penambahan ulasan (rating & review) dari pengguna
@Controller
@RequestMapping("/admin/rating")
public class RatingController {

    @Autowired private RatingService ratingService;
    @Autowired private DestinasiService destinasiService;
    @Autowired private RatingRepository ratingRepository;

    // Memproses penambahan ulasan baru untuk destinasi tertentu dari form ulasan detail destinasi
    @PostMapping("/add")
    public String addRating(
            @RequestParam Long destinasiId,
            @RequestParam int rating,
            @RequestParam String reviewText,
            HttpSession session) {

        // Proteksi: Ambil pengguna terdaftar dari session aktif. Jika belum login, redirect ke halaman login.
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        
        Destinasi d = destinasiService.getById(destinasiId);
        if (d != null) {
            // Membuat objek ulasan baru, otomatis mengambil nama user dari session aktif
            Rating newRating = new Rating(d, rating, reviewText, user.getNama());
            newRating.setCreatedAt(LocalDateTime.now());
            ratingRepository.save(newRating);

            // Mengambil data ulasan lama untuk keperluan pembaruan nilai rata-rata
            double oldRating = d.getRating() != null ? d.getRating() : 0.0;
            int oldCount = d.getReviewCount() != null ? d.getReviewCount() : 0;
            
            // Rumus rata-rata aritmatika untuk memperbarui rating kumulatif destinasi
            double newAvg = (oldRating * oldCount + rating) / (oldCount + 1);
            d.setRating(newAvg);
            d.setReviewCount(oldCount + 1);
            
            // Menyimpan objek destinasi yang diperbarui ratingnya
            destinasiService.save(d);
        }
        // Redirect kembali ke halaman detail destinasi di bagian tab ulasan
        return "redirect:/destinasi/" + destinasiId + "#reviews";
    }
}
