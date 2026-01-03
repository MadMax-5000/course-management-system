package com.fstm.course_manager.entities;

import jakarta.persistence.*;

@Entity
public class Cours {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titre;
    private String description;
    @Column(unique = true)
    private String code;

    @ManyToOne
    @JoinColumn(name = "instructeur_id")
    private Utilisateur instructeur;

    // Constructors
    public Cours() {}

    public Cours(Long id, String titre, String description, String code, Utilisateur instructeur) {
        this.id = id;
        this.titre = titre;
        this.description = description;
        this.code = code;
        this.instructeur = instructeur;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public Utilisateur getInstructeur() { return instructeur; }
    public void setInstructeur(Utilisateur instructeur) { this.instructeur = instructeur; }
}