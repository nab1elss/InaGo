package com.inago.api;

import com.inago.model.Destinasi;
import com.inago.model.Rating;
import com.inago.repository.DestinasiRepository;
import com.inago.repository.RatingRepository;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

// Controller REST API untuk mengelola input rating/ulasan dari aplikasi eksternal
@RestController
@RequestMapping("/api")
public class RatingApiController {

    // Dependency injection untuk akses ke tabel destinasi dan rating
    @Autowired private DestinasiRepository destinasiRepository;
    @Autowired private RatingRepository ratingRepository;

    // Endpoint POST untuk menambahkan rating/ulasan baru via API
    @PostMapping("/rating")
    public ResponseEntity<?> addRating(
            @RequestParam Long id,
            @RequestParam int nilai,
            HttpServletRequest request
    ) {
        // Validasi agar nilai rating harus berada dalam rentang 1 sampai 5
        if (nilai < 1 || nilai > 5) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("nilai must be between 1 and 5");
        }

        // Mencari destinasi berdasarkan ID, jika tidak ditemukan kirim status 404
        Destinasi d = destinasiRepository.findById(id).orElse(null);
        if (d == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("destinasi not found");
        }

        // Membuat objek Rating baru dan menyimpannya ke database
        Rating rating = new Rating(d, nilai, "API Review", "API User");
        ratingRepository.save(rating);

        // Mengambil rating awal dan jumlah ulasan untuk kalkulasi rata-rata baru
        double oldRating = d.getRating() != null ? d.getRating() : 0.0;
        int oldCount = d.getReviewCount() != null ? d.getReviewCount() : 0;

        // Rumus rata-rata bergerak (moving average) untuk memperbarui rating destinasi
        double newAvg = (oldRating * oldCount + nilai) / (oldCount + 1);
        d.setRating(newAvg);
        d.setReviewCount(oldCount + 1);
        
        // Menyimpan perubahan data destinasi
        destinasiRepository.save(d);

        return ResponseEntity.ok("OK");
    }
}
