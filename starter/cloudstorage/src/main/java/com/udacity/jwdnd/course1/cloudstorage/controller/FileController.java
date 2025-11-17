package com.udacity.jwdnd.course1.cloudstorage.controller;

import com.udacity.jwdnd.course1.cloudstorage.model.File;
import com.udacity.jwdnd.course1.cloudstorage.services.FileService;
import com.udacity.jwdnd.course1.cloudstorage.services.UserService;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequestMapping("/file")
public class FileController {

    private final FileService fileService;
    private final UserService userService; // ✅ add this line

    // ✅ update constructor to include UserService
    public FileController(FileService fileService, UserService userService) {
        this.fileService = fileService;
        this.userService = userService;
    }

    @PostMapping("/upload")
    public String uploadFile(Authentication authentication, @RequestParam("fileUpload") MultipartFile file, Model model) {
        try {
            if (file.isEmpty()) {
                model.addAttribute("error", "Please select a file to upload.");
                return "result";
            }

            // ✅ limit to 1MB
            if (file.getSize() > 1048576) {
                model.addAttribute("error", "File size exceeds 1MB limit. Upload a smaller file.");
                return "result";
            }

            String username = authentication.getName();
            Integer userId = userService.getUser(username).getUserid(); // ✅ now valid

            if (fileService.getFileByNameAndUser(file.getOriginalFilename(), userId) != null) {
                model.addAttribute("error", "A file with the same name already exists!");
                return "result";
            }

            fileService.addFile(file, userId);
            model.addAttribute("success", true);

        } catch (Exception e) {
            model.addAttribute("error", "Error uploading file: " + e.getMessage());
        }
        return "result";
    }

    @GetMapping("/download/{filename}")
    public ResponseEntity<ByteArrayResource> downloadFile(Authentication authentication, @PathVariable String filename) {
        String username = authentication.getName();
        Integer userId = userService.getUser(username).getUserid();
        File file = fileService.getFileByNameAndUser(filename, userId);

        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(file.getContenttype()))
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + file.getFilename() + "\"")
                .body(new ByteArrayResource(file.getFiledata()));
    }

    @GetMapping("/delete/{fileId}")
    public String deleteFile(@PathVariable Integer fileId, Model model) {
        fileService.deleteFile(fileId);
        model.addAttribute("success", true);
        return "result";
    }
}
