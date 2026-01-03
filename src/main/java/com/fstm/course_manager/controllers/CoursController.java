package com.fstm.course_manager.controllers;

import com.fstm.course_manager.entities.Cours;
import com.fstm.course_manager.services.CoursService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/cours")
public class CoursController {

    @Autowired
    private CoursService service;

    @GetMapping
    public List<Cours> getAll() {
        return service.getAllCours();
    }

    @PostMapping
    public Cours create(@RequestBody Cours cours) {
        return service.createCours(cours);
    }
    
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteCours(id);
    }
}