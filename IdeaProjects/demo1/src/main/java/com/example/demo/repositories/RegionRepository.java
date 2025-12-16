package com.example.demo.repositories;

import com.example.demo.entity.Region;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RegionRepository extends JpaRepository<Region, Long> {

    Optional<Region> findRegionByNom(String nom);


// Méthodes CRUD déjà fournies par JpaRepository
}
