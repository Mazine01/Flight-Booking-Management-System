package com.example.demo.services;

import com.example.demo.dto.BookingRequest;
import com.example.demo.entities.Booking;
import com.example.demo.entities.Flight;
import com.example.demo.entities.User;
import com.example.demo.enums.BookingStatus;
import com.example.demo.enums.SeatClass;
import com.example.demo.repositories.BookingRepository;
import com.example.demo.repositories.FlightRepository;
import com.example.demo.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;
    private final FlightRepository flightRepository;

    public Booking createBooking(BookingRequest req) {
        User user = userRepository.findById(req.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));
        Flight flight = flightRepository.findById(req.getFlightId())
                .orElseThrow(() -> new RuntimeException("Flight not found"));

        if (flight.getSeats_available() <= 0) {
            throw new RuntimeException("No seats available");
        }

        Booking booking = new Booking();
        booking.setUser(user);
        booking.setFlight(flight);
        booking.setBooking_date(LocalDateTime.now());

        SeatClass seatClass;
        try {
            seatClass = SeatClass.valueOf(req.getSeatClass().toUpperCase());
        } catch (Exception e) {
            seatClass = SeatClass.ECONOMY;
        }
        booking.setSeat_class(seatClass);
        booking.setStatus(BookingStatus.CONFIRMED);

        // decrease available seats
        flight.setSeats_available(flight.getSeats_available() - 1);
        flightRepository.save(flight);

        return bookingRepository.save(booking);
    }

    public void cancelBooking(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        if (booking.getStatus() == BookingStatus.CANCELLED) {
            return;
        }

        booking.setStatus(BookingStatus.CANCELLED);
        bookingRepository.save(booking);

        // return seat
        Flight flight = booking.getFlight();
        flight.setSeats_available(flight.getSeats_available() + 1);
        flightRepository.save(flight);
    }

    public List<Booking> getBookingsForUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return bookingRepository.findByUser(user);
    }

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }
}