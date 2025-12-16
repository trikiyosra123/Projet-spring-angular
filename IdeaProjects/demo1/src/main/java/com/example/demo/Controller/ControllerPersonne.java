package com.example.demo.Controller;

import com.example.demo.Service.PersonneService;
import com.example.demo.entity.Personne;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/personnes")
public class ControllerPersonne {

    @Autowired
    private PersonneService personneService;

    // Lister toutes les personnes
    @GetMapping("/getPersonnes")

    public ResponseEntity<List<Personne>> getAllPersonnes() {
        try {
            List<Personne> personnes = personneService.getAllPersonnes();
            return ResponseEntity.ok(personnes);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    // Ajouter une personne
    @PostMapping("/ajouterPersonne")
    public ResponseEntity<Personne> addPersonne(@RequestBody Personne personne) {
        try {
            Personne savedPersonne = personneService.addPersonne(personne);
            return ResponseEntity.ok(savedPersonne);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    // Supprimer une personne par id
    @DeleteMapping("/supprimerPersonne/{id}")
    public ResponseEntity<Void> deletePersonne(@PathVariable Long id) {
        try {
            personneService.deletePersonne(id);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    // Modifier une personne
    @PutMapping("/modifierPersonne/{id}")
    public ResponseEntity<Personne> updatePersonne(@PathVariable Long id, @RequestBody Personne personne) {
        try {
            Personne updatedPersonne = personneService.updatePersonne(id, personne);
            return ResponseEntity.ok(updatedPersonne);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}