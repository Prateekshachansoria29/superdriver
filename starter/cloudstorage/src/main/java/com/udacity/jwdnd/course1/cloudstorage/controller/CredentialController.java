package com.udacity.jwdnd.course1.cloudstorage.controller;

import com.udacity.jwdnd.course1.cloudstorage.model.Credential;
import com.udacity.jwdnd.course1.cloudstorage.services.CredentialService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/credential")
public class CredentialController {

    private final CredentialService credentialService;

    public CredentialController(CredentialService credentialService) {
        this.credentialService = credentialService;
    }

    @PostMapping
    public String addOrUpdateCredential(Authentication authentication, Credential credential, Model model) {
        Integer userId = ((com.udacity.jwdnd.course1.cloudstorage.model.User) authentication.getPrincipal()).getUserid();
        credential.setUserid(userId);

        if (credential.getCredentialid() == null) {
            credentialService.addCredential(credential);
        } else {
            credentialService.updateCredential(credential);
        }

        model.addAttribute("success", true);
        return "result";
    }

    @GetMapping("/delete/{credentialId}")
    public String deleteCredential(@PathVariable Integer credentialId, Model model) {
        credentialService.deleteCredential(credentialId);
        model.addAttribute("success", true);
        return "result";
    }
}
