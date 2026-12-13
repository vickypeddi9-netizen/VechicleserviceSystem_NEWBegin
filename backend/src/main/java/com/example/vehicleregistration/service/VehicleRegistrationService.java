package com.example.vehicleregistration.service;

import com.example.vehicleregistration.customer.Vechicle_master;
import java.util.List;

public interface VehicleRegistrationService {
    Vechicle_master createVehicle(Vechicle_master vehicle);
    List<Vechicle_master> getAllVehicles();
    Vechicle_master getVehicleById(Long id);
    Vechicle_master updateVehicle(Long id, Vechicle_master vehicle);
    void deleteVehicle(Long id);
}
