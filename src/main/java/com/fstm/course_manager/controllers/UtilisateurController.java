package com.fstm.course_manager.controllers;

import com.fstm.course_manager.entities.Utilisateur;
import com.fstm.course_manager.repositories.UtilisateurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/utilisateurs")
public class UtilisateurController {

    @Autowired
    private UtilisateurRepository repository;

    @PostMapping
    public Utilisateur create(@RequestBody Utilisateur user) {
        return repository.save(user);
    }
    
    @GetMapping
    public List<Utilisateur> getAll() {
        return repository.findAll();
    }
}