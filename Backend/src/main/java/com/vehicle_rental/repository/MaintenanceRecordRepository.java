package com.vehicle_rental.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.vehicle_rental.entity.MaintenanceRecord;

public interface MaintenanceRecordRepository extends JpaRepository<MaintenanceRecord, Long> {

}