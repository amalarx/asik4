package com.example.airlinerest.controller;

import com.example.airlinerest.model.Flight;
import com.example.airlinerest.repository.FlightRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/flights")
public class FlightController {

    private final FlightRepository repo;

    public FlightController(FlightRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Flight> getAll() {
        return repo.findAll();
    }

    @GetMapping("/search")
    public List<Flight> search(@RequestParam String destination) {
        return repo.findByDestination("%" + destination + "%");
    }

    @PostMapping
    public ResponseEntity<String> create(@RequestBody Flight flight) {
        repo.insert(flight);
        return ResponseEntity.ok("Flight added");
    }

    @PutMapping("/{flightNumber}")
    public ResponseEntity<String> update(
            @PathVariable String flightNumber,
            @RequestBody Flight flight) {

        int rows = repo.update(flightNumber, flight);
        if (rows == 0) return ResponseEntity.notFound().build();
        return ResponseEntity.ok("Flight updated");
    }

    @DeleteMapping("/{flightNumber}")
    public ResponseEntity<String> delete(@PathVariable String flightNumber) {
        int rows = repo.delete(flightNumber);
        if (rows == 0) return ResponseEntity.notFound().build();
        return ResponseEntity.ok("Flight deleted");
    }
}
