package com.vehicle.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.vehicle.model.Vehicle;
import com.vehicle.service.VehicleService;

@Controller
public class ViewVehicleController {

    private final VehicleService service;

    public ViewVehicleController(VehicleService service) {
        this.service = service;
    }

    /** Lists all vehicles; optional ?brand=...&year=... filters the list (search). */
    @GetMapping("/view")
    public String viewVehicles(@RequestParam(required = false) String brand,
                               @RequestParam(required = false) String year,
                               Model model) {
        Integer yearValue = null;
        String yearError = null;
        if (year != null && !year.isBlank()) {
            try {
                yearValue = Integer.valueOf(year.trim());
            } catch (NumberFormatException e) {
                yearError = "Year must be a number.";
            }
        }

        List<Vehicle> vehicles = (yearError == null)
                ? service.searchVehicles(brand, yearValue)
                : List.of();

        boolean searching = (brand != null && !brand.isBlank()) || (year != null && !year.isBlank());

        model.addAttribute("vehicles", vehicles);
        model.addAttribute("brand", brand == null ? "" : brand);
        model.addAttribute("year", year == null ? "" : year);
        model.addAttribute("searching", searching);
        model.addAttribute("yearError", yearError);
        return "view_vehicles";
    }
}
