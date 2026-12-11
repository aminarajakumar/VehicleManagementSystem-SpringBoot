package com.vehicle.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vehicle.model.Vehicle;

public interface VehicleRepository extends JpaRepository<Vehicle, Integer> {

    List<Vehicle> findByBrandContainingIgnoreCaseOrderByIdAsc(String brand);

    List<Vehicle> findByYearOrderByIdAsc(Integer year);

    List<Vehicle> findByBrandContainingIgnoreCaseAndYearOrderByIdAsc(String brand, Integer year);
}
