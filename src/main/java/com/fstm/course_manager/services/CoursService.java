package com.fstm.course_manager.services;

import com.fstm.course_manager.entities.Cours;
import com.fstm.course_manager.repositories.CoursRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CoursService {
    @Autowired
    private CoursRepository repository;

    public List<Cours> getAllCours() {
        return repository.findAll();
    }

    public Cours createCours(Cours cours) {
        return repository.save(cours);
    }
    
    public void deleteCours(Long id) {
        repository.deleteById(id);
    }
}