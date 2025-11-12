package com.example.carrefourlocation.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.carrefourlocation.model.Vehicle;
import com.example.carrefourlocation.repository.VehicleRepository;

@Controller
@RequestMapping("/vehicles")
public class VehicleController {

    private final VehicleRepository repo;

    public VehicleController(VehicleRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("vehicles", repo.findAll());
        return "vehicles";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("vehicle", new Vehicle());
        return "vehicle_form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Vehicle vehicle) {
        repo.save(vehicle);
        return "redirect:/vehicles";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        repo.deleteById(id);
        return "redirect:/vehicles";
    }
}
