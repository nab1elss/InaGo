package com.inago.service;

import com.inago.model.Destinasi;
import com.inago.repository.DestinasiRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

// Service class untuk mengelola alur bisnis data destinasi tempat wisata
@Service
public class DestinasiService {
    @Autowired
    private DestinasiRepository repo;

    // Mengambil seluruh data destinasi
    public List<Destinasi> getAll() {
        return repo.findAll();
    }

    // Mengambil destinasi berdasarkan nama wilayah kabupaten
    public List<Destinasi> getByWilayah(String wilayah) {
        return repo.findByWilayah(wilayah);
    }

    // Mengambil destinasi berdasarkan kategori wisata
    public List<Destinasi> getByKategori(String kategori) {
        return repo.findByKategori(kategori);
    }

    // Mengambil destinasi berdasarkan kombinasi wilayah dan kategori wisata
    public List<Destinasi> getByWilayahAndKategori(String wilayah, String kategori) {
        return repo.findByWilayahAndKategori(wilayah, kategori);
    }

    // Mengambil satu data objek destinasi secara spesifik berdasarkan ID
    public Destinasi getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    // Menyimpan atau memperbarui data destinasi wisata ke database
    public void save(Destinasi d) {
        repo.save(d);
    }

    // Menghapus data destinasi wisata dari database berdasarkan ID
    public void delete(Long id) {
        repo.deleteById(id);
    }

    // Mengambil data destinasi wisata dengan rating terbaik (teratas)
    public List<Destinasi> getTopDestinations() {
        return repo.findTopDestinations();
    }

    // Melakukan pencarian bebas berdasarkan kata kunci pencarian
    public List<Destinasi> search(String keyword) {
        return repo.searchDestinasi(keyword);
    }
}
