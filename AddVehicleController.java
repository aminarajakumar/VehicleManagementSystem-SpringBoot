package com.vehicle.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.vehicle.model.Vehicle;
import com.vehicle.service.VehicleService;

import jakarta.validation.Valid;

@Controller
public class AddVehicleController {

    private final VehicleService service;

    public AddVehicleController(VehicleService service) {
        this.service = service;
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("vehicle", new Vehicle());
        return "add_vehicle";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("vehicle") Vehicle vehicle,
                       BindingResult result,
                       RedirectAttributes redirect) {
        if (result.hasErrors()) {
            return "add_vehicle";
        }
        service.saveVehicle(vehicle);
        redirect.addFlashAttribute("message", "Vehicle added successfully.");
        return "redirect:/view";
    }
}
