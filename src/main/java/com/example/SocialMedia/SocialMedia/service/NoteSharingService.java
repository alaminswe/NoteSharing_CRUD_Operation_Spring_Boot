package com.example.SocialMedia.SocialMedia.service;

import com.example.SocialMedia.SocialMedia.entity.NoteSharing;
import com.example.SocialMedia.SocialMedia.repository.NoteSharingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NoteSharingService {

    @Autowired
    private NoteSharingRepository noteSharingRepository;

    public String saveNote(NoteSharing note) {
        noteSharingRepository.save(note);
        return "Note saved successfully!";
    }

    public NoteSharing findById(Long id) {

        NoteSharing note = noteSharingRepository.findById(id).get();
        return note;
    }

    public List< NoteSharing > getAllNotes() {
        return noteSharingRepository.findAll();
    }

    public String deleteNoteById(Long id) {
        noteSharingRepository.deleteById(id);
        return "Note deleted successfully!";
    }
}
