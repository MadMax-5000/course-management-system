package com.fstm.course_manager.controllers;

import com.fstm.course_manager.entities.Commentaire;
import com.fstm.course_manager.repositories.CommentaireRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/commentaires")
public class CommentaireController {

    @Autowired
    private CommentaireRepository repo;

    @GetMapping
    public List<Commentaire> getAll() {
        return repo.findAll();
    }

    @PostMapping
    public Commentaire addComment(@RequestBody Commentaire comment) {
        comment.setDateCommentaire(LocalDate.now());
        return repo.save(comment);
    }
}