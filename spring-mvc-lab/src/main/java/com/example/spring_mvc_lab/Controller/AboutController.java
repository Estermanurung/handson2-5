package com.example.spring_mvc_lab.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AboutController {

    @GetMapping("/about")
    public String about(Model model) {
        model.addAttribute("textHello", "Hello Ester from about page");
        model.addAttribute("alamat", "Bandung, Indonesia");
        model.addAttribute("tempatTanggalLahir", "Lumban Binanga");
        model.addAttribute("email", "2481019@unai.edu");
        model.addAttribute("noTelepon", "08122334567");
        model.addAttribute("pendidikan", "S1 Tehnik Informatika");
        model.addAttribute("hobi", "Bermain Bola Volley,Bernyanyi");
        return "about";
    }
}
