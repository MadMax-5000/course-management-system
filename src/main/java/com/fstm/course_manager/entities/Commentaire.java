package com.fstm.course_manager.entities;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Commentaire {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String texte;
    private LocalDate dateCommentaire;

    @ManyToOne
    @JoinColumn(name = "auteur_id")
    private Utilisateur auteur;

    // A comment can be on a specific Submission...
    @ManyToOne
    @JoinColumn(name = "soumission_id")
    private Soumission soumission;

    // ...OR it can be a general question on the Course
    @ManyToOne
    @JoinColumn(name = "cours_id")
    private Cours cours;

    // Constructor
    public Commentaire() {
        this.dateCommentaire = LocalDate.now();
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTexte() { return texte; }
    public void setTexte(String texte) { this.texte = texte; }

    public LocalDate getDateCommentaire() { return dateCommentaire; }
    public void setDateCommentaire(LocalDate dateCommentaire) { this.dateCommentaire = dateCommentaire; }

    public Utilisateur getAuteur() { return auteur; }
    public void setAuteur(Utilisateur auteur) { this.auteur = auteur; }

    public Soumission getSoumission() { return soumission; }
    public void setSoumission(Soumission soumission) { this.soumission = soumission; }

    public Cours getCours() { return cours; }
    public void setCours(Cours cours) { this.cours = cours; }
}