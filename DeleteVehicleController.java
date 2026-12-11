package com.vehicle.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.vehicle.service.VehicleService;

@Controller
public class DeleteVehicleController {

    private final VehicleService service;

    public DeleteVehicleController(VehicleService service) {
        this.service = service;
    }

    // POST (not GET) so a delete can't be triggered by a link, crawler or prefetch.
    @PostMapping("/delete/{id}")
    public String delete(@PathVariable int id, RedirectAttributes redirect) {
        if (service.deleteVehicle(id)) {
            redirect.addFlashAttribute("message", "Vehicle #" + id + " deleted.");
        } else {
            redirect.addFlashAttribute("error", "Vehicle #" + id + " was not found.");
        }
        return "redirect:/view";
    }
}
