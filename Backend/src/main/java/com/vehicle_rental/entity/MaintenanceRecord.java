package com.vehicle_rental.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "maintenance_records")
public class MaintenanceRecord {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

private Long vehicleId;

private String description;

private double cost;

private LocalDate maintenanceDate;

private LocalDate startDate;

private String status;

public MaintenanceRecord() {
}

public Long getId() {
    return id;
}

public void setId(Long id) {
    this.id = id;
}

public Long getVehicleId() {
    return vehicleId;
}

public void setVehicleId(Long vehicleId) {
    this.vehicleId = vehicleId;
}

public String getDescription() {
    return description;
}

public void setDescription(String description) {
    this.description = description;
}

public double getCost() {
    return cost;
}

public void setCost(double cost) {
    this.cost = cost;
}

public LocalDate getMaintenanceDate() {
    return maintenanceDate;
}

public void setMaintenanceDate(LocalDate maintenanceDate) {
    this.maintenanceDate = maintenanceDate;
}

public LocalDate getStartDate() {
    return startDate;
}

public void setStartDate(LocalDate startDate) {
    this.startDate = startDate;
}

public String getStatus() {
    return status;
}

public void setStatus(String status) {
    this.status = status;
}

}