package com.inago.model;

import jakarta.persistence.*;

// Entity JPA untuk memetakan objek Admin ke tabel "admins" di database
@Entity
@Table(name = "admins")
public class Admin {
    // Primary key dengan auto-increment generator
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String email;
    private String password;
    private String nama;

    // Constructor kosong default yang diwajibkan oleh JPA
    public Admin() {}

    // Constructor untuk menginisialisasi properti admin secara cepat
    public Admin(String email, String password, String nama) {
        this.email = email;
        this.password = password;
        this.nama = nama;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    
    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }
}
