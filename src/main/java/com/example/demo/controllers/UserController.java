package com.example.demo.controllers;

import com.example.demo.dto.BookingRequest;
import com.example.demo.entities.Booking;
import com.example.demo.entities.Flight;
import com.example.demo.services.BookingService;
import com.example.demo.services.FlightService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
@CrossOrigin("*")
public class UserController {

    private final FlightService flightService;
    private final BookingService bookingService;

    @GetMapping("/flights")
    public List<Flight> getFlights() {
        return flightService.getAllFlights();
    }

    @PostMapping("/bookings")
    public Booking bookFlight(@RequestBody BookingRequest request) {
        return bookingService.createBooking(request);
    }

    @DeleteMapping("/bookings/{id}")
    public void cancelBooking(@PathVariable Long id) {
        bookingService.cancelBooking(id);
    }

    @GetMapping("/bookings/user/{userId}")
    public List<Booking> getUserBookings(@PathVariable Long userId) {
        return bookingService.getBookingsForUser(userId);
    }
}
