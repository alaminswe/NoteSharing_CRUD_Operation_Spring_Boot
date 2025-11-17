package com.example.SocialMedia.SocialMedia.repository;

import com.example.SocialMedia.SocialMedia.entity.NoteSharing;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NoteSharingRepository extends JpaRepository<NoteSharing, Long> {
    // Custom query methods can be defined here if needed
}
