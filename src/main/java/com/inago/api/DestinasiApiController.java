package com.inago.api;

import com.inago.model.Destinasi;
import com.inago.repository.DestinasiRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

// Controller REST API untuk mengelola data destinasi wisata dalam format JSON
@RestController
@RequestMapping("/api")
public class DestinasiApiController {

    // Dependency injection untuk memanggil data destinasi dari database
    @Autowired private DestinasiRepository destinasiRepository;

    // Endpoint GET untuk mengambil seluruh daftar destinasi wisata
    @GetMapping("/destinasi")
    public List<Destinasi> getDestinasi() {
        return destinasiRepository.findAll();
    }
}

