package com.sartex.qualityai.repositories;

import com.sartex.qualityai.entities.MeasurementsHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MeasurementsHistoryRepository extends JpaRepository<MeasurementsHistory, Long> {
    // Repository standard pour l'historique du contrôle de qualité
}