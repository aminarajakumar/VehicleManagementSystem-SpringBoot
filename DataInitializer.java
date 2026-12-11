package com.vehicle.util;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

import com.vehicle.model.Vehicle;
import com.vehicle.repository.VehicleRepository;

/**
 * Inserts a few sample vehicles on startup when app.seed-demo-data=true
 * and the table is empty. Disabled by default.
 */
@Component
@ConditionalOnProperty(name = "app.seed-demo-data", havingValue = "true")
public class DataInitializer implements CommandLineRunner {

    private final VehicleRepository repo;

    public DataInitializer(VehicleRepository repo) {
        this.repo = repo;
    }

    @Override
    public void run(String... args) {
        if (repo.count() > 0) {
            return;
        }
        repo.save(new Vehicle("Creta", "Hyundai", 2023, "Amina"));
        repo.save(new Vehicle("Swift", "Maruti", 2020, "Ayush"));
        repo.save(new Vehicle("City", "Honda", 2021, "Sanshia"));
    }
}
