package com.example.demo.services;

import com.example.demo.dto.FlightRequest;
import com.example.demo.entities.Flight;
import com.example.demo.repositories.FlightRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FlightService {
	public Flight getFlightById(Long id) {
	    return flightRepository.findById(id).orElse(null);
	}

    private final FlightRepository flightRepository;

    public List<Flight> getAllFlights() {
        return flightRepository.findAll();
    }

    public Flight createFlight(FlightRequest req) {
        Flight f = new Flight();
        f.setAirline(req.getAirline());
        f.setOrigin(req.getOrigin());
        f.setDestination(req.getDestination());
        f.setDeparture_time(req.getDepartureTime());
        f.setArrival_time(req.getArrivalTime());
        f.setBase_price(req.getBasePrice());
        f.setSeats_total(req.getSeatsTotal());
        f.setSeats_available(req.getSeatsAvailable());
        return flightRepository.save(f);
    }

    public Flight updateFlight(Long id, FlightRequest req) {
        Flight f = flightRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Flight not found"));

        f.setAirline(req.getAirline());
        f.setOrigin(req.getOrigin());
        f.setDestination(req.getDestination());
        f.setDeparture_time(req.getDepartureTime());
        f.setArrival_time(req.getArrivalTime());
        f.setBase_price(req.getBasePrice());
        f.setSeats_total(req.getSeatsTotal());
        f.setSeats_available(req.getSeatsAvailable());
        return flightRepository.save(f);
    }

    public void deleteFlight(Long id) {
        flightRepository.deleteById(id);
    }
}

