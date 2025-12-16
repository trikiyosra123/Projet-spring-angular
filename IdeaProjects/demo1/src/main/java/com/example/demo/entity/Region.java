package com.example.demo.entity;

import jakarta.persistence.*;
@Entity
@Table(name = "REGION")
public class Region {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "region_seq_gen")
    @SequenceGenerator(name = "region_seq_gen", sequenceName = "REGION_SEQ", allocationSize = 1)
    @Column(name = "ID_REGION")
    private Long id;

    @Column(name = "NOM_REGION", nullable = false)  // <-- Ici
    private String nom;

    public Region() {}

    public Region(String nom) {
        this.nom = nom;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
}

