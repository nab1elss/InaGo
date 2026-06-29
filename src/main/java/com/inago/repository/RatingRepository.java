package com.inago.repository;

import com.inago.model.Rating;
import com.inago.model.Destinasi;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

// Repository JPA untuk entitas Rating. Mengelola data ulasan dan skor rating dari database.
public interface RatingRepository extends JpaRepository<Rating, Long> {
    // Mencari daftar ulasan (rating & review) yang dikaitkan ke objek destinasi tertentu
    List<Rating> findByDestinasi(Destinasi destinasi);
    
    // Mencari daftar ulasan destinasi terurut dari yang terbaru (tanggal descending)
    List<Rating> findByDestinasiOrderByCreatedAtDesc(Destinasi destinasi);
}
