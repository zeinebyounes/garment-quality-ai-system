package com.sartex.qualityai.controllers;

import com.sartex.qualityai.entities.MeasurementsHistory;
import com.sartex.qualityai.services.QualityControlService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/quality")
@CrossOrigin(origins = "*")
public class QualityControlController {

    @Autowired
    private QualityControlService qualityControlService;

    @PostMapping("/check")
    public ResponseEntity<MeasurementsHistory> checkPieceQuality(@RequestBody Map<String, Object> requestData) {
        Double waist = Double.parseDouble(requestData.get("waist").toString());
        Double length = Double.parseDouble(requestData.get("length").toString());
        String targetSize = requestData.get("targetSize").toString();
        String imageUrl = requestData.get("imageUrl").toString();

        MeasurementsHistory result = qualityControlService.processQualityControl(waist, length, targetSize, imageUrl);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/history")
    public ResponseEntity<List<MeasurementsHistory>> getHistory() {
        return ResponseEntity.ok(qualityControlService.getFullHistory());
    }
}