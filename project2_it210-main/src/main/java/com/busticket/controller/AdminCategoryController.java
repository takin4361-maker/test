package com.busticket.controller;

import com.busticket.repository.LocationRepository;
import com.busticket.repository.RouteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
public class AdminCategoryController {

    @Autowired
    private LocationRepository locationRepository;

    @Autowired
    private RouteRepository routeRepository;

    @GetMapping("/locations")
    public String listLocations(Model model) {
        model.addAttribute("locations", locationRepository.findAll());
        return "admin/location-manage";
    }

    @GetMapping("/routes")
    public String listRoutes(Model model) {
        model.addAttribute("routes", routeRepository.findAll());
        return "admin/route-manage";
    }
}