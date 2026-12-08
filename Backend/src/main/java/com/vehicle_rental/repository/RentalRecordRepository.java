package com.vehicle_rental.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.vehicle_rental.entity.RentalRecord;

public interface RentalRecordRepository extends JpaRepository<RentalRecord, Long> {

}