package com.example.demo.Service;

import com.example.demo.entity.Region;
import com.example.demo.repositories.RegionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RegionService {

    @Autowired
    private RegionRepository regionRepository;

    // Lister toutes les régions
    public List<Region> getAllRegions() {
        return regionRepository.findAll();
    }

    // Ajouter une région
    public Region addRegion(Region region) {
        return regionRepository.save(region);
    }

    // Trouver une région par id
    public Optional<Region> getRegionById(Long id) {
        return regionRepository.findById(id);
    }

    // Mettre à jour une région
    public Region updateRegion(Long id, Region regionDetails) {
        Region region = regionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Région non trouvée avec l'id : " + id));

        region.setNom(regionDetails.getNom());

        return regionRepository.save(region);
    }

    // Supprimer une région
    public void deleteRegion(Long id) {
        regionRepository.deleteById(id);
    }

    // Sauvegarder une région (similaire à savePersonne)
    public Region saveRegion(Region region) {
        return regionRepository.save(region);
    }
}
