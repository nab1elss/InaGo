package com.inago.controller;

import com.inago.model.Destinasi;
import com.inago.model.Rating;
import com.inago.model.User;
import com.inago.model.Wishlist;
import com.inago.repository.RatingRepository;
import com.inago.repository.WishlistRepository;
import com.inago.service.DestinasiService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

// Controller Spring MVC untuk menampilkan destinasi wisata (daftar destinasi dan rincian detail destinasi)
@Controller
public class DestinationController {

    // Dependency injection untuk mengakses logik bisnis data destinasi
    @Autowired
    private DestinasiService destinasiService;

    @Autowired
    private WishlistRepository wishlistRepo;

    // Dependency injection untuk memanggil data ulasan (ratings)
    @Autowired
    private RatingRepository ratingRepository;

    // Halaman daftar destinasi. Memerlukan autentikasi login. Mendukung fitur filter wilayah dan pencarian keyword bebas
    @GetMapping("/destinasi")
    public String destinasi(@RequestParam(required = false) String wilayah, 
                            @RequestParam(required = false) String keyword, 
                            HttpSession session, Model model) {
        // Proteksi halaman: Jika user belum masuk, arahkan ke login dan simpan URL tujuan asal untuk redirect pasca login
        if (session.getAttribute("user") == null) {
            String redirectUrl = "/destinasi";
            if (wilayah != null && !wilayah.isEmpty()) {
                redirectUrl += "?wilayah=" + wilayah;
            }
            if (keyword != null && !keyword.isEmpty()) {
                redirectUrl += (redirectUrl.contains("?") ? "&" : "?") + "keyword=" + java.net.URLEncoder.encode(keyword, java.nio.charset.StandardCharsets.UTF_8);
            }
            return "redirect:/login?redirect=" + redirectUrl;
        }
        
        // Mengambil daftar destinasi berdasarkan parameter pencarian, wilayah, atau seluruh data
        List<Destinasi> list;
        if (keyword != null && !keyword.isEmpty()) {
            list = destinasiService.search(keyword); // Pencarian bebas menggunakan kata kunci
        } else if (wilayah != null && !wilayah.isEmpty()) {
            list = destinasiService.getByWilayah(wilayah); // Filter berdasarkan nama wilayah kabupaten
        } else {
            list = destinasiService.getAll(); // Mengambil seluruh daftar destinasi wisata
        }
        
        model.addAttribute("destinasiList", list);
        model.addAttribute("activeWilayah", wilayah);
        model.addAttribute("keyword", keyword);
        return "destinasi";
    }

    @GetMapping({"/destinasi/{id}", "/detail/{id}"})
    public String detail(@PathVariable Long id, HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        
        // Memeriksa keabsahan ID destinasi
        Destinasi d = destinasiService.getById(id);
        if (d == null) {
            return "redirect:/";
        }
        
        model.addAttribute("destinasi", d);
        // Mengambil daftar ulasan dan komentar pengguna untuk destinasi ini terurut dari yang terbaru
        model.addAttribute("ratings", ratingRepository.findByDestinasiOrderByCreatedAtDesc(d));

        boolean inWishlist = false;
        if (user != null) {
            inWishlist = wishlistRepo.findByUserAndDestinasi(user, d).isPresent();
        }
        model.addAttribute("inWishlist", inWishlist);

        // Algoritma rekomendasi sederhana: Mengambil destinasi serupa dengan kategori yang sama (maksimal 4)
        List<Destinasi> allSameCategory = destinasiService.getByKategori(d.getKategori());
        List<Destinasi> similar = allSameCategory.stream()
            .filter(item -> !item.getId().equals(d.getId()))
            .limit(4)
            .collect(java.util.stream.Collectors.toList());
        model.addAttribute("similarDestinations", similar);
        
        return "destinasi-detail";
    }
}
