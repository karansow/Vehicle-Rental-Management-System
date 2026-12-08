package com.vehicle_rental.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;

import com.vehicle_rental.entity.VehicleCategory;
import com.vehicle_rental.repository.VehicleCategoryRepository;

@RestController
@RequestMapping("/api/categories")
@CrossOrigin(origins = "*")
public class VehicleCategoryController {

@Autowired
private VehicleCategoryRepository repository;

@GetMapping
public List<VehicleCategory> getAllCategories() {
    return repository.findAll();
}

@PostMapping
public VehicleCategory addCategory(@RequestBody VehicleCategory category) {
    return repository.save(category);
}

@DeleteMapping("/{id}")
public void deleteCategory(@PathVariable Long id) {
    repository.deleteById(id);
}

}