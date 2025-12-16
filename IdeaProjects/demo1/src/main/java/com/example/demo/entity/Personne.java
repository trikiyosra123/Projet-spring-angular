package com.example.demo.entity;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

@Entity
@Table(name = "PERSONNE")
public class Personne {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_PERSONNE")
    @SequenceGenerator(name = "SEQ_PERSONNE", sequenceName = "SEQ_PERSONNE", allocationSize = 1)    private Long id;

    private String nom; String prenom;



    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "departement_id")
    @JsonIgnoreProperties({"departement"})
    private Departement departement;

    public void setId(Long id) {
        this.id = id;
    }


    public Departement getDepartement() {
        return departement;
    }

    public void setDepartement(Departement departement) {
        this.departement = departement;
    }


    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getPrenom() {
        return prenom;
    }

    public String getNom() {
        return nom;
    }

    public Long getId() {
        return id;
    }
    @Override
    public String toString() {
        return "Personne{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", departement=" + (departement != null ? departement.getNom() : "null") +
                '}';
    }

}

