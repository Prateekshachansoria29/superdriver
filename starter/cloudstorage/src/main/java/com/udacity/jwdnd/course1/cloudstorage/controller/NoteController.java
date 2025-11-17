package com.udacity.jwdnd.course1.cloudstorage.controller;

import com.udacity.jwdnd.course1.cloudstorage.model.Notes;
import com.udacity.jwdnd.course1.cloudstorage.services.NoteService;
import com.udacity.jwdnd.course1.cloudstorage.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/note")
public class NoteController {

    private final NoteService noteService;
    private final UserService userService;

    @Autowired
    public NoteController(NoteService noteService, UserService userService) {
        this.noteService = noteService;
        this.userService = userService;
    }

  
    @PostMapping("/add")
    public String addOrUpdateNote(@ModelAttribute Notes note,
                                  Authentication authentication,
                                  Model model) {
        String username = authentication.getName();
        Integer userId = userService.getUser(username).getUserid();
        note.setUserId(userId);

        if (note.getNoteId() == null) {
            // Create a new note
            noteService.addNote(note);
            model.addAttribute("resultSuccess", "Note added successfully!");
        } else {
            // Update existing note
            noteService.updateNote(note);
            model.addAttribute("resultSuccess", "Note updated successfully!");
        }

        // Redirect back to the home page to see the updated note list
        return "redirect:/home";
    }

   
    @GetMapping("/delete/{noteId}")
    public String deleteNote(@PathVariable Integer noteId, Model model) {
        noteService.deleteNote(noteId);
        model.addAttribute("resultSuccess", "Note deleted successfully!");
        return "redirect:/home";
    }
}
