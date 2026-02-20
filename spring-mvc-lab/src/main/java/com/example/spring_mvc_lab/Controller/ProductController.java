package com.example.spring_mvc_lab.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ProductController {
    @GetMapping("/produk")
    public String produk() {
        return "produk";
    }
}

