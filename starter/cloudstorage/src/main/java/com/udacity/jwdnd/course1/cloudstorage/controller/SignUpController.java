package com.udacity.jwdnd.course1.cloudstorage.controller;

import com.udacity.jwdnd.course1.cloudstorage.model.User;
import com.udacity.jwdnd.course1.cloudstorage.services.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class SignUpController {

    private final UserService userService;

    public SignUpController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/signup")
    public String signupView() {
        return "signup";
    }

   @PostMapping("/signup")
public String signupUser(@ModelAttribute User user, Model model) {
    try {
        boolean usernameExists = !userService.isUsernameAvailable(user.getUsername());

        if (usernameExists) {
            model.addAttribute("signupError", "Username already exists!");
            return "signup";
        }

        int rowsAdded = userService.createUser(user);
        if (rowsAdded < 0) {
            model.addAttribute("signupError", "There was an error signing you up. Please try again.");
            return "signup";
        }

        model.addAttribute("signupSuccess", true);
        return "redirect:/login";  // ✅ Redirects immediately after signup
    } catch (Exception e) {
        model.addAttribute("signupError", "Unexpected error: " + e.getMessage());
        return "signup";
    }
}

}
