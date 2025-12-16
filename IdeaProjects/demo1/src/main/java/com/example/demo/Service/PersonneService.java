package com.example.demo.Service;

import com.example.demo.entity.Personne;
import com.example.demo.repositories.PersonneRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PersonneService {

    @Autowired
    private PersonneRepository personneRepository;

    // Lister toutes les personnes
    public List<Personne> getAllPersonnes() {
        return personneRepository.findAll();
    }

    // Ajouter une personne
    public Personne addPersonne(Personne personne) {
        return personneRepository.save(personne);
    }

    // Trouver une personne par id
    public Optional<Personne> getPersonneById(Long id) {
        return personneRepository.findById(id);
    }

    // Mettre à jour une personne
    public Personne updatePersonne(Long id, Personne personneDetails) {
        Personne personne = personneRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Personne non trouvée avec l'id : " + id));

        personne.setNom(personneDetails.getNom());
        personne.setPrenom(personneDetails.getPrenom());

        return personneRepository.save(personne);
    }

    // Supprimer une personne
    public void deletePersonne(Long id) {
        personneRepository.deleteById(id);
    }
    // Dans PersonneService.java
    public Personne savePersonne(Personne personne) {
        // ... (Logique d'appel au Repository pour enregistrer)
        return personneRepository.save(personne);
    }
}
