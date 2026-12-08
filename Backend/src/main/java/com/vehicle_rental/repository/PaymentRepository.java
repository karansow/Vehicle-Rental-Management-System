package com.vehicle_rental.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.vehicle_rental.entity.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

}