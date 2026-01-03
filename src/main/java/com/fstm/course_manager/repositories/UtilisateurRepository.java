package com.fstm.course_manager.repositories;
import com.fstm.course_manager.entities.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;
public interface UtilisateurRepository extends JpaRepository<Utilisateur, Long> {}