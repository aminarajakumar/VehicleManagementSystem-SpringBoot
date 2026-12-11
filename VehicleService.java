package com.vehicle.service;

import java.util.List;
import java.util.Optional;

import com.vehicle.model.Vehicle;

public interface VehicleService {

    Vehicle saveVehicle(Vehicle vehicle);

    List<Vehicle> getAllVehicles();

    Optional<Vehicle> getVehicleById(int id);

    /** Updates an existing vehicle. Returns empty if no vehicle has this id. */
    Optional<Vehicle> updateVehicle(int id, Vehicle updated);

    /** Returns true if a vehicle was deleted, false if the id did not exist. */
    boolean deleteVehicle(int id);

    /** Search by brand (partial, case-insensitive) and/or exact year. Both optional. */
    List<Vehicle> searchVehicles(String brand, Integer year);

    long countVehicles();
}
