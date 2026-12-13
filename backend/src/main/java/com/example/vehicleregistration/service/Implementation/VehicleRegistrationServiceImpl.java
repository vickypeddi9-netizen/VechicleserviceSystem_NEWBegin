package com.example.vehicleregistration.service.Implementation;

import com.example.vehicleregistration.customer.Vechicle_master;
import com.example.vehicleregistration.repository.VehicleRepository;
import com.example.vehicleregistration.service.VehicleRegistrationService;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class VehicleRegistrationServiceImpl implements VehicleRegistrationService {

    private final VehicleRepository vehicleRepository;

    public VehicleRegistrationServiceImpl(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    @Override
    public Vechicle_master createVehicle(Vechicle_master vehicle) {
        vehicle.setId(null);
        return vehicleRepository.save(vehicle);
    }

    @Override
    public List<Vechicle_master> getAllVehicles() {
        return vehicleRepository.findAll();
    }

    @Override
    public Vechicle_master getVehicleById(Long id) {
        return vehicleRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Vehicle not found"));
    }

    @Override
    public Vechicle_master updateVehicle(Long id, Vechicle_master vehicle) {
        Vechicle_master existingVehicle = getVehicleById(id);
        existingVehicle.setRegistrationNumber(vehicle.getRegistrationNumber());
        existingVehicle.setBrand(vehicle.getBrand());
        existingVehicle.setModel(vehicle.getModel());
        existingVehicle.setVehicleType(vehicle.getVehicleType());
        return vehicleRepository.save(existingVehicle);
    }

    @Override
    public void deleteVehicle(Long id) {
        vehicleRepository.delete(getVehicleById(id));
    }
}
