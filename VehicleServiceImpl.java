package com.vehicle.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.vehicle.model.Vehicle;
import com.vehicle.repository.VehicleRepository;

@Service
@Transactional
public class VehicleServiceImpl implements VehicleService {

    private final VehicleRepository repo;

    public VehicleServiceImpl(VehicleRepository repo) {
        this.repo = repo;
    }

    @Override
    public Vehicle saveVehicle(Vehicle vehicle) {
        return repo.save(vehicle);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Vehicle> getAllVehicles() {
        return repo.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Vehicle> getVehicleById(int id) {
        return repo.findById(id);
    }

    @Override
    public Optional<Vehicle> updateVehicle(int id, Vehicle updated) {
        return repo.findById(id).map(existing -> {
            existing.setModel(updated.getModel());
            existing.setBrand(updated.getBrand());
            existing.setYear(updated.getYear());
            existing.setOwnername(updated.getOwnername());
            return repo.save(existing);
        });
    }

    @Override
    public boolean deleteVehicle(int id) {
        if (!repo.existsById(id)) {
            return false;
        }
        repo.deleteById(id);
        return true;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Vehicle> searchVehicles(String brand, Integer year) {
        boolean hasBrand = brand != null && !brand.isBlank();
        String b = hasBrand ? brand.trim() : null;

        if (hasBrand && year != null) {
            return repo.findByBrandContainingIgnoreCaseAndYearOrderByIdAsc(b, year);
        }
        if (hasBrand) {
            return repo.findByBrandContainingIgnoreCaseOrderByIdAsc(b);
        }
        if (year != null) {
            return repo.findByYearOrderByIdAsc(year);
        }
        return repo.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public long countVehicles() {
        return repo.count();
    }
}
