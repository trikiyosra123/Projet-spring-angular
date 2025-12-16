package com.example.demo.repositories;

import com.example.demo.entity.Personne;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PersonneRepository extends JpaRepository<Personne, Long> {
    // findAll(), findById(), save(), deleteById() sont déjà fournis par JpaRepository
    // Tu peux ajouter ici des méthodes personnalisées si nécessaire

}
