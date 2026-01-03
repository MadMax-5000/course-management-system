package com.fstm.course_manager.entities;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Soumission {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDate dateSoumission;
    private String fichierUrl; // e.g., "homework.pdf"
    private Double note;       // The Grade
    private String commentairesInstructeur;

    @ManyToOne
    @JoinColumn(name = "etudiant_id")
    private Utilisateur etudiant;

    @ManyToOne
    @JoinColumn(name = "projet_id")
    private Projet projet;

    // Constructors
    public Soumission() {}

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDate getDateSoumission() { return dateSoumission; }
    public void setDateSoumission(LocalDate dateSoumission) { this.dateSoumission = dateSoumission; }

    public String getFichierUrl() { return fichierUrl; }
    public void setFichierUrl(String fichierUrl) { this.fichierUrl = fichierUrl; }

    public Double getNote() { return note; }
    public void setNote(Double note) { this.note = note; }

    public String getCommentairesInstructeur() { return commentairesInstructeur; }
    public void setCommentairesInstructeur(String comments) { this.commentairesInstructeur = comments; }

    public Utilisateur getEtudiant() { return etudiant; }
    public void setEtudiant(Utilisateur etudiant) { this.etudiant = etudiant; }

    public Projet getProjet() { return projet; }
    public void setProjet(Projet projet) { this.projet = projet; }
}