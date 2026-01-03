package com.fstm.course_manager.repositories;
import com.fstm.course_manager.entities.Cours;
import org.springframework.data.jpa.repository.JpaRepository;
public interface CoursRepository extends JpaRepository<Cours, Long> {}