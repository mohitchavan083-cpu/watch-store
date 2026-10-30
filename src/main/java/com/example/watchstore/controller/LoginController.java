package com.example.watchstore.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    // Open Login Page
    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }


    // Login Process
    @PostMapping("/login")
    public String login(
            @RequestParam String email,
            @RequestParam String password,
            Model model) {

        // Demo Login
        if (email.equals("admin@gmail.com")
                && password.equals("admin123")) {

            return "redirect:/";
        }

        model.addAttribute("error",
                "Invalid email or password!");

        return "login";
    }
}