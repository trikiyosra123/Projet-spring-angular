package com.example.demo.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "DEPARTEMENT")
public class Departement {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_departement")
    @SequenceGenerator(name = "seq_departement", sequenceName = "seq_departement", allocationSize = 1)
    @JsonIgnoreProperties({"departement"})
    private Long id;
    private String nom;
    private String description;
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "region_id")
    private Region region;


    @OneToMany(mappedBy = "departement")
    private List<Personne> personnes;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
    public void setRegion(Region region) {
        this.region = region;
    }


    public Region getRegion() {
        return region;
    }
    // toString pour debug
    @Override
    public String toString() {
        return "Departement{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", description='" + description + '\'' +
                '}';
    }



}
