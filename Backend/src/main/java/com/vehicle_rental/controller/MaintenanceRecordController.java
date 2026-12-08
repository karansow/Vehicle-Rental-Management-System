package com.vehicle_rental.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;

import com.vehicle_rental.entity.MaintenanceRecord;
import com.vehicle_rental.repository.MaintenanceRecordRepository;

@RestController
@RequestMapping("/api/maintenance")
@CrossOrigin(origins = "*")
public class MaintenanceRecordController {

    @Autowired
    private MaintenanceRecordRepository repository;

    @GetMapping
    public List<MaintenanceRecord> getAllMaintenance() {
        return repository.findAll();
    }

    @PostMapping
    public MaintenanceRecord addMaintenance(@RequestBody MaintenanceRecord maintenance) {
        return repository.save(maintenance);
    }

    @DeleteMapping("/{id}")
    public void deleteMaintenance(@PathVariable Long id) {
        repository.deleteById(id);
    }
}