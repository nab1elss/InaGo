package com.inago.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

// Entity JPA untuk menyimpan data ulasan dan rating tempat wisata dari pengguna
@Entity
public class Rating {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    // Hubungan Many-to-One dengan tabel Destinasi
    @ManyToOne
    @JoinColumn(name = "destinasi_id")
    private Destinasi destinasi;
    
    private int rating; // Nilai rating yang berkisar dari 1 sampai 5
    
    @Column(columnDefinition = "TEXT")
    private String reviewText; // Teks ulasan atau komentar dari pengguna
    
    private String reviewerName;
    private String reviewerAvatar; // Menyimpan link atau referensi gambar profil pengulas
    private LocalDateTime createdAt;

    // Constructor kosong default
    public Rating() {}

    // Constructor inisialisasi ulasan dan rating destinasi
    public Rating(Destinasi destinasi, int rating, String reviewText, String reviewerName) {
        this.destinasi = destinasi;
        this.rating = rating;
        this.reviewText = reviewText;
        this.reviewerName = reviewerName;
        this.createdAt = LocalDateTime.now();
    }

    // Aksi otomatis sebelum objek disimpan (PrePersist) untuk mengeset tanggal pembuatan secara otomatis
    @PrePersist
    protected void onCreate() {
        if (createdAt == null) {
            createdAt = LocalDateTime.now();
        }
    }

    // getter setter
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public Destinasi getDestinasi() { return destinasi; }
    public void setDestinasi(Destinasi destinasi) { this.destinasi = destinasi; }
    
    public int getRating() { return rating; }
    public void setRating(int rating) { this.rating = rating; }
    
    public String getReviewText() { return reviewText; }
    public void setReviewText(String reviewText) { this.reviewText = reviewText; }
    
    public String getReviewerName() { return reviewerName; }
    public void setReviewerName(String reviewerName) { this.reviewerName = reviewerName; }
    
    public String getReviewerAvatar() { return reviewerAvatar; }
    public void setReviewerAvatar(String reviewerAvatar) { this.reviewerAvatar = reviewerAvatar; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
