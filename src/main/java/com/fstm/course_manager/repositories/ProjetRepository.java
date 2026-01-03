package com.fstm.course_manager.repositories;
import com.fstm.course_manager.entities.Projet;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ProjetRepository extends JpaRepository<Projet, Long> {}