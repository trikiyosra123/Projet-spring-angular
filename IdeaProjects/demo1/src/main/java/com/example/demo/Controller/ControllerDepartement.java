package com.example.demo.Controller;

import com.example.demo.Service.DepartementService;
import com.example.demo.entity.Departement;
import com.example.demo.entity.Region;
import com.example.demo.repositories.DepartementRepository;
import com.example.demo.repositories.RegionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departements")
@CrossOrigin(origins = "http://localhost:4200")
public class ControllerDepartement {

    @Autowired
    private DepartementService departementService;

    // 1. LISTER TOUS LES DÉPARTEMENTS
    @GetMapping("/getDepartements")
    public List<Departement> getAllDepartements() {
        return departementService.getAllDepartements();
    }

    // 2. AJOUTER UN DÉPARTEMENT
    @PostMapping("/AjouterDepartement")
    public ResponseEntity<Departement> addDepartement(@RequestBody Departement dept) {
        Departement saved = departementService.addDepartement(dept);
        return ResponseEntity.ok(saved);
    }

    // 3. MODIFIER UN DÉPARTEMENT
    @PutMapping("/modifierDepartement/{id}")
    public ResponseEntity<Departement> updateDepartement(@PathVariable Long id,
                                                         @RequestBody Departement departementDetails) {
        try {
            Departement updatedDept = departementService.updateDepartement(id, departementDetails);
            return ResponseEntity.ok(updatedDept);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }

    // 4. SUPPRIMER UN DÉPARTEMENT
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDepartement(@PathVariable Long id) {
        try {
            departementService.deleteDepartement(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}