package com.example.vehicleregistration.service;

import com.example.vehicleregistration.customer.Vechicle_master;

public interface VechicleService {
    void performVehicleOperation(Vechicle_master vehicle);
    double calculateServiceCost();
}
