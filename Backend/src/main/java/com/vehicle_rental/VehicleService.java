package com.vehicle_rental;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vehicle_rental.repository.VehicleRepository;
import com.vehicle_rental.entity.Vehicle;

@Service
public class VehicleService {

@Autowired
private VehicleRepository vehicleRepository;

public List<Vehicle> getAllVehicles() {
    return vehicleRepository.findAll();
}

public Vehicle saveVehicle(Vehicle vehicle) {
    return vehicleRepository.save(vehicle);
} 

public void deleteVehicle(Integer id) {
    vehicleRepository.deleteById(id);
}

}