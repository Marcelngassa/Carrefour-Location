package com.example.carrefourlocation.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.carrefourlocation.model.Reservation;
import com.example.carrefourlocation.model.Vehicle;
import com.example.carrefourlocation.repository.ReservationRepository;
import com.example.carrefourlocation.repository.VehicleRepository;

import java.time.LocalDate;
import java.util.Optional;

@Controller
@RequestMapping("/reservations")
public class ReservationController {

    private final ReservationRepository reservationRepo;
    private final VehicleRepository vehicleRepo;

    public ReservationController(ReservationRepository reservationRepo, VehicleRepository vehicleRepo) {
        this.reservationRepo = reservationRepo;
        this.vehicleRepo = vehicleRepo;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("reservations", reservationRepo.findAll());
        return "reservations";
    }

    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("reservation", new Reservation());
        model.addAttribute("vehicles", vehicleRepo.findAll());
        return "reservation_form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Reservation reservation, @RequestParam Long vehicleId) {
        Optional<Vehicle> v = vehicleRepo.findById(vehicleId);
        v.ifPresent(reservation::setVehicle);
        if (reservation.getStartDate() == null) reservation.setStartDate(LocalDate.now());
        reservationRepo.save(reservation);
        return "redirect:/reservations";
    }
}
