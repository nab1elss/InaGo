package com.inago.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Wishlist {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "destinasi_id")
    private Destinasi destinasi;

    private LocalDateTime tanggalDitambahkan;

    public Wishlist() {}

    public Wishlist(User user, Destinasi destinasi) {
        this.user = user;
        this.destinasi = destinasi;
        this.tanggalDitambahkan = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public Destinasi getDestinasi() { return destinasi; }
    public void setDestinasi(Destinasi destinasi) { this.destinasi = destinasi; }
    public LocalDateTime getTanggalDitambahkan() { return tanggalDitambahkan; }
    public void setTanggalDitambahkan(LocalDateTime tanggalDitambahkan) { this.tanggalDitambahkan = tanggalDitambahkan; }
}
