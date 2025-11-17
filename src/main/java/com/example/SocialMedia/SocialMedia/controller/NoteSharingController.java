package com.example.SocialMedia.SocialMedia.controller;


import com.example.SocialMedia.SocialMedia.entity.NoteSharing;
import com.example.SocialMedia.SocialMedia.service.NoteSharingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class NoteSharingController {

    @Autowired
    private NoteSharingService noteSharingService;

    @PostMapping("/createnotes")
    public String createNotes(@RequestBody NoteSharing note) {
        noteSharingService.saveNote(note);
        return "Note created successfully!";
    }

    @GetMapping("/byId")
    public NoteSharing findById(@RequestParam Long id) {
        NoteSharing noteSharing = noteSharingService.findById(id);
        return noteSharing;
    }

    @GetMapping("/getAll")
    public List<NoteSharing> findAll() {
        List<NoteSharing> noteSharing = noteSharingService.getAllNotes();
        return noteSharing;
    }

    @DeleteMapping("/delete")
    public String deleteNote(@RequestParam Long id) {
        noteSharingService.deleteNoteById(id);
        return "Note deleted successfully!";
    }
}
