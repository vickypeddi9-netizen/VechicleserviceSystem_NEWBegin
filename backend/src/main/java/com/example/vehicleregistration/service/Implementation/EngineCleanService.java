package com.example.vehicleregistration.service.Implementation;

import com.example.vehicleregistration.customer.Vechicle_master;
import com.example.vehicleregistration.service.VechicleService;

public class EngineCleanService implements VechicleService {
    @Override
    public void performVehicleOperation(Vechicle_master vehicle) {
        // Implementation for engine cleaning operation
        System.out.println("Performing engine cleaning for vehicle: " + vehicle.getRegistrationNumber());
    }

    @Override
    public double calculateServiceCost() {
        // Implementation for calculating the cost of engine cleaning service
        return 100.0; // Example cost
    }
}
