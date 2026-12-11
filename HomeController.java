package com.vehicle.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.vehicle.service.VehicleService;

@Controller
public class HomeController {

    private final VehicleService service;

    public HomeController(VehicleService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("total", service.countVehicles());
        return "index";
    }
}
