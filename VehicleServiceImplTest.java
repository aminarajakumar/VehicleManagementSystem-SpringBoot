package com.vehicle.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.vehicle.model.Vehicle;
import com.vehicle.repository.VehicleRepository;

@ExtendWith(MockitoExtension.class)
class VehicleServiceImplTest {

    @Mock
    private VehicleRepository repo;

    @InjectMocks
    private VehicleServiceImpl service;

    @Test
    void searchWithNoFiltersReturnsAll() {
        when(repo.findAll()).thenReturn(List.of(new Vehicle("City", "Honda", 2021, "Sanshia")));
        assertEquals(1, service.searchVehicles("  ", null).size());
    }

    @Test
    void searchByBrandOnly() {
        when(repo.findByBrandContainingIgnoreCaseOrderByIdAsc("honda"))
                .thenReturn(List.of(new Vehicle("City", "Honda", 2021, "Sanshia")));
        assertEquals(1, service.searchVehicles(" honda ", null).size());
    }

    @Test
    void searchByYearOnly() {
        when(repo.findByYearOrderByIdAsc(2020))
                .thenReturn(List.of(new Vehicle("Swift", "Maruti", 2020, "Ayush")));
        assertEquals(1, service.searchVehicles(null, 2020).size());
    }

    @Test
    void searchByBrandAndYear() {
        when(repo.findByBrandContainingIgnoreCaseAndYearOrderByIdAsc("maruti", 2020))
                .thenReturn(List.of(new Vehicle("Swift", "Maruti", 2020, "Ayush")));
        assertEquals(1, service.searchVehicles("maruti", 2020).size());
    }

    @Test
    void updateCopiesFieldsOntoExistingVehicle() {
        Vehicle existing = new Vehicle("Old", "OldBrand", 2000, "OldOwner");
        when(repo.findById(5)).thenReturn(Optional.of(existing));
        when(repo.save(any(Vehicle.class))).thenAnswer(inv -> inv.getArgument(0));

        Optional<Vehicle> result = service.updateVehicle(5, new Vehicle("City", "Honda", 2021, "Sanshia"));

        assertTrue(result.isPresent());
        assertEquals("City", result.get().getModel());
        assertEquals("Honda", result.get().getBrand());
        assertEquals(2021, result.get().getYear());
        assertEquals("Sanshia", result.get().getOwnername());
    }

    @Test
    void updateMissingVehicleReturnsEmpty() {
        when(repo.findById(99)).thenReturn(Optional.empty());
        assertTrue(service.updateVehicle(99, new Vehicle("A", "B", 2020, "C")).isEmpty());
        verify(repo, never()).save(any(Vehicle.class));
    }

    @Test
    void deleteMissingVehicleReturnsFalse() {
        when(repo.existsById(42)).thenReturn(false);
        assertFalse(service.deleteVehicle(42));
        verify(repo, never()).deleteById(any());
    }

    @Test
    void deleteExistingVehicleReturnsTrue() {
        when(repo.existsById(1)).thenReturn(true);
        assertTrue(service.deleteVehicle(1));
        verify(repo).deleteById(1);
    }
}
