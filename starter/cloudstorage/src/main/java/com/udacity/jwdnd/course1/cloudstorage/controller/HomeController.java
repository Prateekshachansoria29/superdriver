package com.udacity.jwdnd.course1.cloudstorage.controller;

import com.udacity.jwdnd.course1.cloudstorage.model.File;
import com.udacity.jwdnd.course1.cloudstorage.model.Notes;
import com.udacity.jwdnd.course1.cloudstorage.model.Credential;
import com.udacity.jwdnd.course1.cloudstorage.services.FileService;
import com.udacity.jwdnd.course1.cloudstorage.services.NoteService;
import com.udacity.jwdnd.course1.cloudstorage.services.CredentialService;
import com.udacity.jwdnd.course1.cloudstorage.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final FileService fileService;
    private final NoteService noteService;
    private final CredentialService credentialService;
    private final UserService userService;

    @Autowired
    public HomeController(FileService fileService,
                          NoteService noteService,
                          CredentialService credentialService,
                          UserService userService) {
        this.fileService = fileService;
        this.noteService = noteService;
        this.credentialService = credentialService;
        this.userService = userService;
    }

    
    @GetMapping("/home")
    public String getHomePage(Authentication authentication, Model model) {
        try {
            if (authentication == null || !authentication.isAuthenticated()) {
                
                return "redirect:/login";
            }

            String username = authentication.getName();
            Integer userId = userService.getUser(username).getUserid();

           
            model.addAttribute("files", fileService.getFiles(userId));
            model.addAttribute("notes", noteService.getNotes(userId));
            model.addAttribute("credentials", credentialService.getCredentials(userId));

            
            return "home";

        } catch (Exception e) {
            
            model.addAttribute("isError", true);
            model.addAttribute("errorMessage", "An unexpected error occurred while loading your home page.");
            return "result";
        }
    }
}
