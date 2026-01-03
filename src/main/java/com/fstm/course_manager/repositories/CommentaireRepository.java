package com.fstm.course_manager.repositories;
import com.fstm.course_manager.entities.Commentaire;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommentaireRepository extends JpaRepository<Commentaire, Long> {
    // We will use standard methods, but you can add custom ones here if needed
}