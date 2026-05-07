package com.busticket.controller;

import com.busticket.entity.Bus;
import com.busticket.repository.BusRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/buses")
public class AdminBusController {

    @Autowired
    private BusRepository busRepository;

    @GetMapping
    public String listBuses(Model model) {
        model.addAttribute("buses", busRepository.findAll());
        return "admin/bus-manage";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("bus", new Bus());
        return "admin/bus-form";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Integer id, Model model) {
        Bus bus = busRepository.findById(id).orElse(null);
        if (bus == null) {
            return "redirect:/admin/buses";
        }
        model.addAttribute("bus", bus);
        return "admin/bus-form";
    }

    @PostMapping("/save")
    public String saveBus(@Valid @ModelAttribute("bus") Bus bus, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "admin/bus-form";
        }
        busRepository.save(bus);
        return "redirect:/admin/buses";
    }

    @GetMapping("/delete/{id}")
    public String deleteBus(@PathVariable Integer id) {
        busRepository.deleteById(id);
        return "redirect:/admin/buses";
    }
}