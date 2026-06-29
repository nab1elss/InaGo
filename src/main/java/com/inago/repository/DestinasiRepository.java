package com.inago.repository;

import com.inago.model.Destinasi;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

// Repository JPA untuk entitas Destinasi. Mengelola operasi database untuk data tempat wisata.
public interface DestinasiRepository extends JpaRepository<Destinasi, Long> {
    
    // Mencari daftar destinasi berdasarkan wilayah (contoh: "Banyumas", "Cilacap")
    List<Destinasi> findByWilayah(String wilayah);

    // Mencari daftar destinasi berdasarkan kategori (contoh: "Wisata Alam", "Wisata Kuliner")
    List<Destinasi> findByKategori(String kategori);

    // Mencari destinasi berdasarkan wilayah dan kategori tertentu sekaligus
    List<Destinasi> findByWilayahAndKategori(String wilayah, String kategori);

    // Query kustom JPA untuk mengambil 8 tempat wisata dengan rating tertinggi untuk ditampilkan di halaman utama
    @org.springframework.data.jpa.repository.Query("SELECT d FROM Destinasi d ORDER BY d.rating DESC LIMIT 8")
    List<Destinasi> findTopDestinations();

    // Menghitung jumlah total tempat wisata berdasarkan kategori tertentu
    long countByKategori(String kategori);

    // Query pencarian fleksibel untuk mencocokkan kata kunci ke nama, kategori, deskripsi, lokasi, maupun wilayah destinasi secara case-insensitive
    @org.springframework.data.jpa.repository.Query("SELECT d FROM Destinasi d WHERE " +
            "LOWER(d.nama) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(d.kategori) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(d.deskripsi) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(d.lokasi) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(d.wilayah) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Destinasi> searchDestinasi(@org.springframework.data.repository.query.Param("keyword") String keyword);
}
