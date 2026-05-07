package com.busticket.controller;

import com.busticket.entity.Trip;
import com.busticket.repository.BusRepository;
import com.busticket.repository.RouteRepository;
import com.busticket.repository.TripRepository;
import com.busticket.service.TripService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/trips")
public class AdminTripController {

    @Autowired private TripRepository tripRepository;
    @Autowired private BusRepository busRepository;
    @Autowired private RouteRepository routeRepository;
    @Autowired private TripService tripService;

    @GetMapping
    public String listTrips(Model model) {
        model.addAttribute("trips", tripRepository.findAll());
        return "admin/trip-manage";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("trip", new Trip());
        model.addAttribute("buses", busRepository.findAll());
        model.addAttribute("routes", routeRepository.findAll());
        return "admin/trip-form";
    }

    @PostMapping("/save")
    public String saveTrip(@Valid @ModelAttribute("trip") Trip trip, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("buses", busRepository.findAll());
            model.addAttribute("routes", routeRepository.findAll());
            return "admin/trip-form";
        }
        tripService.createTripAndGenerateSeats(trip);
        return "redirect:/admin/trips";
    }

    @GetMapping("/delete/{id}")
    public String deleteTrip(@PathVariable Integer id) {
        tripService.deleteTrip(id);
        return "redirect:/admin/trips";
    }
}