package com.udacity.jwdnd.course1.cloudstorage.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController {

    
    @GetMapping("/login")
    public String loginView(Model model, String error, String logout) {
        if (error != null) {
            model.addAttribute("loginError", "Invalid username or password.");
        }

        if (logout != null) {
            model.addAttribute("logoutMsg", "You have been logged out successfully.");
        }

        return "login"; 
    }
}
