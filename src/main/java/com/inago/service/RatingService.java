package com.inago.service;

import com.inago.model.Rating;
import com.inago.repository.RatingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

// Service class untuk mengelola ulasan (rating & review) tempat wisata
@Service
public class RatingService {
    @Autowired private RatingRepository repo;
    
    // Menyimpan data rating/ulasan baru ke database
    public void save(Rating rating) { repo.save(rating); }
}
