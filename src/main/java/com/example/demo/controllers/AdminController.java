package com.example.demo.controllers;

import com.example.demo.dto.FlightRequest;
import com.example.demo.entities.Booking;
import com.example.demo.entities.Flight;
import com.example.demo.services.BookingService;
import com.example.demo.services.FlightService;
import lombok.RequiredArgsConstructor;
import com.example.demo.services.FlightService;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
@CrossOrigin("*")
public class AdminController {

    private final FlightService flightService;
    private final BookingService bookingService;

    @PostMapping("/flights")
    public Flight addFlight(@RequestBody FlightRequest request) {
        return flightService.createFlight(request);
    }

    @PutMapping("/flights/{id}")
    public Flight updateFlight(@PathVariable Long id,
                               @RequestBody FlightRequest request) {
        return flightService.updateFlight(id, request);
    }
    @GetMapping("/flights/{id}")
    public ResponseEntity<Flight> getFlightById(@PathVariable Long id) {
        Flight flight = flightService.getFlightById(id);

        if (flight == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(flight);
    }
    @DeleteMapping("/flights/{id}")
    public void deleteFlight(@PathVariable Long id) {
        flightService.deleteFlight(id);
    }

    @GetMapping("/flights")
    public List<Flight> getAllFlights() {
        return flightService.getAllFlights();
    }

    @GetMapping("/bookings")
    public List<Booking> getAllBookings() {
        return bookingService.getAllBookings();
    }
}