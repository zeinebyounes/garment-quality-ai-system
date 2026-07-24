package com.sartex.qualityai.services;

import com.sartex.qualityai.entities.MeasurementsHistory;
import com.sartex.qualityai.entities.SizeGrid;
import com.sartex.qualityai.repositories.MeasurementsHistoryRepository;
import com.sartex.qualityai.repositories.SizeGridRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class QualityControlService {

    @Autowired
    private MeasurementsHistoryRepository historyRepository;

    @Autowired
    private SizeGridRepository sizeGridRepository;

    // Logique pour analyser une pièce reçue de l'AI
    public MeasurementsHistory processQualityControl(Double waist, Double length, String targetSize, String imageUrl) {
        List<SizeGrid> grid = sizeGridRepository.findAll();
        String calculatedSize = "UNKNOWN";
        String status = "DEFAUT";

        // 1. Chercher la taille correspondante aux mesures détectées
        for (SizeGrid s : grid) {
            if (waist >= s.getMinWaistCm() && waist <= s.getMaxWaistCm() &&
                length >= s.getMinLengthCm() && length <= s.getMaxLengthCm()) {
                calculatedSize = s.getSizeLabel();
                break;
            }
        }

        // 2. Vérifier si la taille calculée correspond à la taille ciblée (targetSize)
        if (calculatedSize.equals(targetSize)) {
            status = "CONFORME";
        }

        // 3. Sauvegarder dans l'historique
        MeasurementsHistory history = new MeasurementsHistory();
        history.setImageUrl(imageUrl);
        history.setDetectedWaistCm(waist);
        history.setDetectedLengthCm(length);
        history.setCalculatedSize(calculatedSize);
        history.setStatus(status);
        history.setCreatedAt(LocalDateTime.now());

        return historyRepository.save(history);
    }

    public List<MeasurementsHistory> getFullHistory() {
        return historyRepository.findAll();
    }
}