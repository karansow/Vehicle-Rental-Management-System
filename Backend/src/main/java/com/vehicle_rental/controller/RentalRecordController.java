package com.vehicle_rental.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.vehicle_rental.entity.RentalRecord;
import com.vehicle_rental.repository.RentalRecordRepository;

@RestController
@RequestMapping("/api/rental-records")
@CrossOrigin(origins = "*")
public class RentalRecordController {

@Autowired
private RentalRecordRepository rentalRecordRepository;

@GetMapping
public List<RentalRecord> getAllRentalRecords() {
    return rentalRecordRepository.findAll();
}

@PostMapping
public RentalRecord addRentalRecord(@RequestBody RentalRecord rentalRecord) {
    return rentalRecordRepository.save(rentalRecord);
}

@GetMapping("/{id}")
public RentalRecord getRentalRecordById(@PathVariable Long id) {
    return rentalRecordRepository.findById(id).orElse(null);
}

@PutMapping("/{id}")
public RentalRecord updateRentalRecord(@PathVariable Long id,
                                       @RequestBody RentalRecord rentalRecord) {
    rentalRecord.setId(id);
    return rentalRecordRepository.save(rentalRecord);
}

@DeleteMapping("/{id}")
public String deleteRentalRecord(@PathVariable Long id) {
    rentalRecordRepository.deleteById(id);
    return "Rental Record Deleted Successfully";
}

}