package com.inago.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

// Controller Spring MVC untuk mengatur navigasi halaman "About"
@Controller
public class AboutController {

    // Menangani request GET ke URL "/about" dan mengembalikan view template "about.html"
    @GetMapping("/about")
    public String about() {
        return "about";
    }
}
