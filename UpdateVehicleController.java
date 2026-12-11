package com.vehicle.controller;

import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.vehicle.model.Vehicle;
import com.vehicle.service.VehicleService;

import jakarta.validation.Valid;

@Controller
public class UpdateVehicleController {

    private final VehicleService service;

    public UpdateVehicleController(VehicleService service) {
        this.service = service;
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable int id, Model model, RedirectAttributes redirect) {
        Optional<Vehicle> vehicle = service.getVehicleById(id);
        if (vehicle.isEmpty()) {
            redirect.addFlashAttribute("error", "Vehicle #" + id + " was not found.");
            return "redirect:/view";
        }
        model.addAttribute("vehicle", vehicle.get());
        return "update_vehicle";
    }

    @PostMapping("/update/{id}")
    public String update(@PathVariable int id,
                         @Valid @ModelAttribute("vehicle") Vehicle vehicle,
                         BindingResult result,
                         RedirectAttributes redirect) {
        if (result.hasErrors()) {
            vehicle.setId(id); // keep the id available for the form action
            return "update_vehicle";
        }
        Optional<Vehicle> saved = service.updateVehicle(id, vehicle);
        if (saved.isEmpty()) {
            redirect.addFlashAttribute("error", "Vehicle #" + id + " was not found.");
        } else {
            redirect.addFlashAttribute("message", "Vehicle #" + id + " updated successfully.");
        }
        return "redirect:/view";
    }
}
