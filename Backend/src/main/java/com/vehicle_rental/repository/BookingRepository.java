package com.vehicle_rental.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.vehicle_rental.entity.Booking;

public interface BookingRepository extends JpaRepository<Booking, Long> {

}