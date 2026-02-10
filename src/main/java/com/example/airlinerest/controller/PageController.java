package com.example.airlinerest.controller;

import com.example.airlinerest.service.FlightService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    private final FlightService service;

    public PageController(FlightService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("flights", service.getAll());
        return "flights";
    }
}




