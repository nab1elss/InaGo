package com.inago.repository;

import com.inago.model.Destinasi;
import com.inago.model.User;
import com.inago.model.Wishlist;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface WishlistRepository extends JpaRepository<Wishlist, Long> {
    List<Wishlist> findByUserOrderByTanggalDitambahkanDesc(User user);
    Optional<Wishlist> findByUserAndDestinasi(User user, Destinasi destinasi);
}
