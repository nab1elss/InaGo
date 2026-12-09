# InaGo — Jelajahi Keindahan Jawa Tengah

**InaGo** adalah portal informasi pariwisata dan kuliner Jawa Tengah yang mencakup destinasi unggulan di wilayah **Banyumas, Cilacap, Kebumen, dan Purbalingga**.

[![Live Demo](https://img.shields.io/badge/Live%20Demo-Vercel-000000?style=for-the-badge&logo=vercel&logoColor=white)](https://inago.vercel.app)

> **Live Demo (Tampilan Frontend):** [https://inago.vercel.app](https://inago.vercel.app)

---

## Tampilan Produk

### 1. Landing Page & Hero Section
![Landing Page Hero](docs/screenshots/landing-hero.png)

### 2. Destinasi Pilihan & Tempat Wisata Terpopuler
![Destinasi & Tempat Wisata Pilihan](docs/screenshots/landing-destinations.png)

### 3. Halaman Eksplorasi, Pencarian & Filter
![Halaman Eksplorasi](docs/screenshots/explore-page.png)

### 4. Halaman Detail Destinasi
![Halaman Detail Destinasi](docs/screenshots/detail-page.png)

---

## Fitur Utama

- **Landing Page Modern**: Hero section, statistik wisata Jawa Tengah, kartu destinasi per wilayah, serta carousel tempat wisata terpopuler.
- **Pencarian & Filter Interaktif**: Filter destinasi berdasarkan wilayah (*Banyumas, Cilacap, Kebumen, Purbalingga*), kategori (*Wisata Alam, Kuliner, Sejarah, Budaya*), serta pengurutan berdasarkan rating tertinggi atau nama (A–Z).
- **Detail Destinasi Lengkap**: Menampilkan deskripsi lengkap, harga tiket masuk, jam operasional, fasilitas, rating & ulasan, serta rekomendasi destinasi serupa di wilayah yang sama.
- **Backend Spring Boot (Fullstack)**: Tersedia versi aplikasi web lengkap dengan autentikasi, manajemen data destinasi, sistem rating/ulasan, dan database H2.

---

## Teknologi yang Digunakan

- **Backend**: Java 17, Spring Boot 3.2.5 (Spring Web, Spring Data JPA, Spring Boot Actuator)
- **Template & Frontend**: Thymeleaf, HTML5, CSS3, JavaScript
- **Database**: H2 Database
- **Demo Hosting**: Vercel (Static UI Demo di folder [`demo/`](demo/))

---

## Struktur Proyek

```text
InaGo/
├── demo/                   # Versi statis frontend untuk demo Vercel
│   ├── css/style.css
│   ├── js/
│   │   ├── data.js
│   │   └── demo.js
│   ├── index.html          # Landing page demo
│   ├── explore.html        # Halaman eksplorasi & filter
│   └── detail.html         # Halaman detail destinasi
├── docs/screenshots/       # Screenshot tampilan produk untuk dokumentasi
├── src/                    # Source code utama Spring Boot & Thymeleaf
└── pom.xml                 # Konfigurasi Maven
```

---

## Menjalankan Secara Lokal

### 1. Menjalankan Aplikasi Spring Boot (Fullstack)
Pastikan **Java 17** dan **Maven** sudah terpasang:

```bash
mvn spring-boot:run
```

Lalu buka browser dan akses `http://localhost:8080`.

### 2. Membuka Demo Statis
Buka `demo/index.html` menggunakan Live Server atau browser, atau kunjungi langsung versi live-nya di [https://inago.vercel.app](https://inago.vercel.app).

---

© 2026 **InaGo** — Created & Designed by Nabil
