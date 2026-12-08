package com.vehicle_rental.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.vehicle_rental.entity.Vehicle;

public interface VehicleRepository extends JpaRepository<Vehicle, Integer> {

}