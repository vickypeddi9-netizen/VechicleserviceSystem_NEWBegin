package com.example.vehicleregistration.repository;

import com.example.vehicleregistration.customer.Vechicle_master;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VehicleRepository extends JpaRepository<Vechicle_master, Long> {
}
