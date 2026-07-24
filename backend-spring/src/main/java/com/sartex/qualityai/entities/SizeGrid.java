package com.sartex.qualityai.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "size_grid")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SizeGrid {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "size_label", nullable = false)
    private String sizeLabel; // '40', '42', 'M', 'L'

    @Column(name = "min_waist_cm", nullable = false)
    private Double minWaistCm;

    @Column(name = "max_waist_cm", nullable = false)
    private Double maxWaistCm;

    @Column(name = "min_length_cm", nullable = false)
    private Double minLengthCm;

    @Column(name = "max_length_cm", nullable = false)
    private Double maxLengthCm;
}