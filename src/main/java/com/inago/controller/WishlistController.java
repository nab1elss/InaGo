package com.inago.controller;

import com.inago.model.Destinasi;
import com.inago.model.User;
import com.inago.model.Wishlist;
import com.inago.repository.DestinasiRepository;
import com.inago.repository.WishlistRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
@RequestMapping("/wishlist")
public class WishlistController {

    @Autowired
    private WishlistRepository wishlistRepo;
    
    @Autowired
    private DestinasiRepository destinasiRepo;

    @GetMapping
    public String viewWishlist(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        
        java.util.List<Wishlist> items = new java.util.ArrayList<>(wishlistRepo.findByUserOrderByTanggalDitambahkanDesc(user));
        items.removeIf(item -> item.getDestinasi() == null);
        
        model.addAttribute("wishlistItems", items);
        return "wishlist";
    }

    @PostMapping("/toggle")
    public String toggleWishlist(@RequestParam Long destinasiId, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        
        Destinasi d = destinasiRepo.findById(destinasiId).orElse(null);
        if (d != null) {
            Optional<Wishlist> existing = wishlistRepo.findByUserAndDestinasi(user, d);
            if (existing.isPresent()) {
                wishlistRepo.delete(existing.get());
            } else {
                wishlistRepo.save(new Wishlist(user, d));
            }
        }
        return "redirect:/destinasi/" + destinasiId;
    }
}
