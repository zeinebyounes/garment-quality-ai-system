package com.sartex.qualityai.services;

import com.sartex.qualityai.entities.SizeGrid;
import com.sartex.qualityai.repositories.SizeGridRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SizeGridService {

    @Autowired
    private SizeGridRepository sizeGridRepository;

    public List<SizeGrid> getAllSizes() {
        return sizeGridRepository.findAll();
    }

    public SizeGrid saveSize(SizeGrid sizeGrid) {
        return sizeGridRepository.save(sizeGrid);
    }
}