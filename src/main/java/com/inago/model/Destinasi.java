package com.inago.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

// Entity JPA untuk memetakan data destinasi wisata ke tabel "destinasi" di database
@Entity
public class Destinasi {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String nama;
    private String wilayah; // Menyimpan nama kabupaten wilayah destinasi
    private String kategori; // Kategori destinasi (misal: "Wisata Alam", "Wisata Kuliner")
    
    @Column(length = 2000)
    private String deskripsi;
    
    @Column(columnDefinition = "LONGTEXT")
    private String deskripsiSejarah;
    
    @Column(columnDefinition = "TEXT")
    private String gambarUrl; // URL gambar utama destinasi
    
    // Properti linkGambar1 s.d. linkGambar8 untuk galeri gambar tambahan
    @Column(columnDefinition = "TEXT")
    private String linkGambar1;
    @Column(columnDefinition = "TEXT")
    private String linkGambar2;
    @Column(columnDefinition = "TEXT")
    private String linkGambar3;
    @Column(columnDefinition = "TEXT")
    private String linkGambar4;
    @Column(columnDefinition = "TEXT")
    private String linkGambar5;
    @Column(columnDefinition = "TEXT")
    private String linkGambar6;
    @Column(columnDefinition = "TEXT")
    private String linkGambar7;
    @Column(columnDefinition = "TEXT")
    private String linkGambar8;
    
    @Column(columnDefinition = "LONGTEXT")
    private String linkMaps; // Menyimpan kode iframe embed dari Google Maps
    
    private String hargaTiket;
    private String jamBuka;
    private String lokasi;
    private String kontak;
    
    private Double ratingDefault;
    private Double rating; // Nilai rata-rata ulasan yang dihitung secara dinamis
    private Integer reviewCount; // Total jumlah ulasan masuk
    
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    // Hubungan One-to-Many ke tabel Rating (Ulasan) dengan tipe Cascade ALL
    @OneToMany(mappedBy = "destinasi", cascade = CascadeType.ALL)
    private List<Rating> ratings;

    // Trigger JPA otomatis saat insert data
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    // Trigger JPA otomatis saat update data
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    // Constructor kosong default
    public Destinasi() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }
    
    public String getWilayah() { return wilayah; }
    public void setWilayah(String wilayah) { this.wilayah = wilayah; }
    
    public String getKategori() { return kategori; }
    public void setKategori(String kategori) { this.kategori = kategori; }
    
    public String getDeskripsi() { return deskripsi; }
    public void setDeskripsi(String deskripsi) { this.deskripsi = deskripsi; }
    
    public String getDeskripsiSejarah() { return deskripsiSejarah; }
    public void setDeskripsiSejarah(String deskripsiSejarah) { this.deskripsiSejarah = deskripsiSejarah; }
    
    public String getGambarUrl() { return gambarUrl; }
    public void setGambarUrl(String gambarUrl) { this.gambarUrl = gambarUrl; }
    
    public String getLinkGambar1() { return linkGambar1; }
    public void setLinkGambar1(String linkGambar1) { this.linkGambar1 = linkGambar1; }
    public String getLinkGambar2() { return linkGambar2; }
    public void setLinkGambar2(String linkGambar2) { this.linkGambar2 = linkGambar2; }
    public String getLinkGambar3() { return linkGambar3; }
    public void setLinkGambar3(String linkGambar3) { this.linkGambar3 = linkGambar3; }
    public String getLinkGambar4() { return linkGambar4; }
    public void setLinkGambar4(String linkGambar4) { this.linkGambar4 = linkGambar4; }
    public String getLinkGambar5() { return linkGambar5; }
    public void setLinkGambar5(String linkGambar5) { this.linkGambar5 = linkGambar5; }
    public String getLinkGambar6() { return linkGambar6; }
    public void setLinkGambar6(String linkGambar6) { this.linkGambar6 = linkGambar6; }
    public String getLinkGambar7() { return linkGambar7; }
    public void setLinkGambar7(String linkGambar7) { this.linkGambar7 = linkGambar7; }
    public String getLinkGambar8() { return linkGambar8; }
    public void setLinkGambar8(String linkGambar8) { this.linkGambar8 = linkGambar8; }
    
    public String getLinkMaps() { return linkMaps; }
    public void setLinkMaps(String linkMaps) { this.linkMaps = linkMaps; }
    
    public String getHargaTiket() { return hargaTiket; }
    public void setHargaTiket(String hargaTiket) { this.hargaTiket = hargaTiket; }
    
    public String getJamBuka() { return jamBuka; }
    public void setJamBuka(String jamBuka) { this.jamBuka = jamBuka; }
    
    public String getLokasi() { return lokasi; }
    public void setLokasi(String lokasi) { this.lokasi = lokasi; }
    
    public String getKontak() { return kontak; }
    public void setKontak(String kontak) { this.kontak = kontak; }
    
    public Double getRatingDefault() { return ratingDefault; }
    public void setRatingDefault(Double ratingDefault) { this.ratingDefault = ratingDefault; }
    
    public Double getRating() { return rating; }
    public void setRating(Double rating) { this.rating = rating; }
    
    public Integer getReviewCount() { return reviewCount; }
    public void setReviewCount(Integer reviewCount) { this.reviewCount = reviewCount; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
    
    public List<Rating> getRatings() { return ratings; }
    public void setRatings(List<Rating> ratings) { this.ratings = ratings; }
}
