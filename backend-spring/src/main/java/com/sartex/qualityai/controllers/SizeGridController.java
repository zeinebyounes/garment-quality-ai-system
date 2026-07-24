package com.sartex.qualityai.controllers;

import com.sartex.qualityai.entities.SizeGrid;
import com.sartex.qualityai.services.SizeGridService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/sizes")
@CrossOrigin(origins = "*") // Bechk l-Angular y-connecti men ghir CORS blocks
public class SizeGridController {

    @Autowired
    private SizeGridService sizeGridService;

    @GetMapping
    public ResponseEntity<List<SizeGrid>> getAllSizes() {
        return ResponseEntity.ok(sizeGridService.getAllSizes());
    }

    @PostMapping
    public ResponseEntity<SizeGrid> createSize(@RequestBody SizeGrid sizeGrid) {
        return ResponseEntity.ok(sizeGridService.saveSize(sizeGrid));
    }
}