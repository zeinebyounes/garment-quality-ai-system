package com.sartex.qualityai.repositories;

import com.sartex.qualityai.entities.SizeGrid;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SizeGridRepository extends JpaRepository<SizeGrid, Long> {
    // Repository standard pour gérer la grille des tailles
}