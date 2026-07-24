package com.sartex.qualityai.entities;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "measurements_history")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MeasurementsHistory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "image_url")
    private String imageUrl;

    @Column(name = "detected_waist_cm")
    private Double detectedWaistCm;

    @Column(name = "detected_length_cm")
    private Double detectedLengthCm;

    @Column(name = "calculated_size")
    private String calculatedSize;

    private String status; // 'CONFORME' ou 'DEFAUT'

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
}