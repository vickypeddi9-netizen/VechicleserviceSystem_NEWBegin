package com.example.vehicleregistration.repository;

import com.example.vehicleregistration.customer.Customer_master;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer_master, Long> {
    java.util.Optional<Customer_master> findByPhoneNumber(String phoneNumber);
}
