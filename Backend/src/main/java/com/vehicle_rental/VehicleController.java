package com.vehicle_rental;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PutMapping;

import com.vehicle_rental.entity.Vehicle;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {

@Autowired
private VehicleService vehicleService;

@GetMapping
public List<Vehicle> getAllVehicles() {
    return vehicleService.getAllVehicles();
}

@PostMapping
public Vehicle addVehicle(@RequestBody Vehicle vehicle) {
    return vehicleService.saveVehicle(vehicle);
}
@PutMapping("/{id}")
public Vehicle updateVehicle(@PathVariable Long id, @RequestBody Vehicle vehicle) {

    vehicle.setId(id);

    return vehicleService.saveVehicle(vehicle);
}

@DeleteMapping("/{id}")
public String deleteVehicle(@PathVariable Integer id) {
    vehicleService.deleteVehicle(id);
    return "Vehicle deleted successfully!";
}

}