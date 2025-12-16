package com.example.demo.Service;

import com.example.demo.entity.Departement;
import com.example.demo.entity.Region;
import com.example.demo.repositories.DepartementRepository;
import com.example.demo.repositories.RegionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
@Service
public class DepartementService {

    @Autowired
    private DepartementRepository departementRepository;

    @Autowired
    private RegionRepository regionRepository;

    // 1. LISTER TOUS LES DÉPARTEMENTS
    public List<Departement> getAllDepartements() {
        return departementRepository.findAll();
    }

    // 2. AJOUTER UN DÉPARTEMENT (TRÈS SIMPLE - une seule ligne)
    public Departement addDepartement(Departement dept) {
        // Vérifier si le département a une région
        if (dept.getRegion() != null && dept.getRegion().getId() != null) {
            Long regionId = dept.getRegion().getId();
            Region existingRegion = regionRepository.findById(regionId)
                    .orElseThrow(() -> new RuntimeException("Région non trouvée avec l'id : " + regionId));
            dept.setRegion(existingRegion);
        } else {
            // Si la région n'a pas d'ID, on la met à null (ou on lève une exception)
            dept.setRegion(null);
            // Ou bien : throw new RuntimeException("La région doit avoir un ID");
        }
        return departementRepository.save(dept);
    }

    // 3. MODIFIER UN DÉPARTEMENT
    public Departement updateDepartement(Long id, Departement departementDetails) {
        // Trouver le département existant
        Departement departement = departementRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Département non trouvé"));

        // Modifier les champs simples
        departement.setNom(departementDetails.getNom());
        departement.setDescription(departementDetails.getDescription());

        // Gérer la région si fournie
        if (departementDetails.getRegion() != null) {
            Region region = departementDetails.getRegion();

            if (region.getId() != null) {
                // Vérifier que la région existe
                Region existingRegion = regionRepository.findById(region.getId())
                        .orElseThrow(() -> new RuntimeException("Région non trouvée avec l'id : " + region.getId()));
                departement.setRegion(existingRegion);
            } else {
                // Nouvelle région
                Optional<Region> existingRegion = regionRepository.findRegionByNom(region.getNom());
                if (existingRegion.isPresent()) {
                    departement.setRegion(existingRegion.get());
                } else {
                    Region savedRegion = regionRepository.save(region);
                    departement.setRegion(savedRegion);
                }
            }
        }
        return departementRepository.save(departement);
    }

    // 4. SUPPRIMER UN DÉPARTEMENT
    public void deleteDepartement(Long id) {
        departementRepository.deleteById(id);
    }
}
