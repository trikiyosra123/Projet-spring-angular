package com.example.demo.Controller;

import com.example.demo.Service.RegionService;
import com.example.demo.entity.Region;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/regions")
public class ControllerRegion {

    @Autowired
    private RegionService regionService;

    // Lister toutes les régions
    @GetMapping("/getRegions")
    public List<Region> getAllRegions() {
        return regionService.getAllRegions();
    }

    // Ajouter une région
    @PostMapping("/AjouterRegion")
    public Region createRegion(@RequestBody Region region) {
        return regionService.saveRegion(region);
    }

    // Trouver une région par id
    @GetMapping("/{id}")
    public ResponseEntity<Region> getRegionById(@PathVariable Long id) {
        return regionService.getRegionById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Modifier une région par ID
    @PutMapping("/modifierRegion/{id}")
    public ResponseEntity<String> modifierRegion(
            @PathVariable Long id,
            @RequestBody Region regionDetails) {

        return regionService.getRegionById(id)
                .map(region -> {
                    region.setNom(regionDetails.getNom());
                    regionService.saveRegion(region);
                    return ResponseEntity.ok("La région a été modifiée avec succès !");
                })
                .orElse(ResponseEntity.status(404).body("Région non trouvée."));
    }

    // Supprimer une région
    @DeleteMapping("/deleteRegion/{id}")
    public ResponseEntity<String> deleteRegion(@PathVariable Long id) {
        return regionService.getRegionById(id)
                .map(region -> {
                    regionService.deleteRegion(id);
                    return ResponseEntity.ok("La région a été supprimée avec succès !");
                })
                .orElse(ResponseEntity.status(404).body("Région non trouvée."));
    }

}
