package com.fstm.course_manager.controllers;

import com.fstm.course_manager.entities.*;
import com.fstm.course_manager.repositories.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
public class ProjetController {

    @Autowired ProjetRepository projetRepo;
    @Autowired SoumissionRepository soumissionRepo;

    // 1. Create an Assignment for a Course
    @PostMapping("/projets")
    public Projet createProjet(@RequestBody Projet projet) {
        return projetRepo.save(projet);
    }

    // 2. Student Submits work
    @PostMapping("/soumissions")
    public Soumission submitWork(@RequestBody Soumission soumission) {
        // Automatically set today's date
        soumission.setDateSoumission(java.time.LocalDate.now());
        return soumissionRepo.save(soumission);
    }

    // 3. Instructor Grades work (Update the submission)
    @PutMapping("/soumissions/{id}/grade")
    public Soumission gradeWork(@PathVariable Long id, @RequestBody Soumission gradedWork) {
        Soumission existing = soumissionRepo.findById(id).orElse(null);
        if(existing != null) {
            existing.setNote(gradedWork.getNote());
            existing.setCommentairesInstructeur(gradedWork.getCommentairesInstructeur());
            return soumissionRepo.save(existing);
        }
        return null;
    }
}