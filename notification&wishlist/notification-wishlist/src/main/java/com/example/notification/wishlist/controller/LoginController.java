package com.example.notification.wishlist.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpSession;

@Controller
public class LoginController {

    // Show login page
    @GetMapping("/login")
    public String showLogin() {
        return "login"; // points to login.html
    }

    // Handle login form submission
    @PostMapping("/login")
    public String doLogin(@RequestParam String username,
                          @RequestParam String password,
                          HttpSession session) {

        // Simple dummy login logic
        if ("admin".equals(username) && "admin".equals(password)) {
            session.setAttribute("user", username);
            return "redirect:/wishlist"; // ✅ redirect to wishlist after successful login
        }

        // ❌ OLD: return "login?error";
        // ✅ NEW: redirect back to login page with ?error param
        return "redirect:/login?error=true";
    }

    // Logout
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
