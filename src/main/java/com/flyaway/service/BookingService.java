package com.flyaway.service;

import com.flyaway.dto.BookingRequest;
import com.flyaway.dto.BookingResponseDTO;
import com.flyaway.entity.Booking;
import com.flyaway.entity.Flight;
import com.flyaway.entity.User;
import com.flyaway.event.BookingCreatedEvent;
import com.flyaway.exception.BadRequestException;
import com.flyaway.repository.BookingRepository;
import com.flyaway.repository.FlightRepository;
import com.flyaway.repository.UserRepository;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;

@Service
public class BookingService {
    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;
    private final FlightRepository flightRepository;
    private final ApplicationEventPublisher eventPublisher;

    public BookingService(BookingRepository bookingRepository,
                          UserRepository userRepository,
                          FlightRepository flightRepository,
                          ApplicationEventPublisher eventPublisher) {
        this.bookingRepository = bookingRepository;
        this.userRepository = userRepository;
        this.flightRepository = flightRepository;
        this.eventPublisher = eventPublisher;
    }

    @Transactional
    public Booking bookFlight(BookingRequest request, Long authenticatedUserId) {
        if (request == null || request.getFlightId() == null) {
            throw new BadRequestException("Flight id is required");
        }
        User user = userRepository.findById(authenticatedUserId)
                .orElseThrow(() -> new BadRequestException("User not found"));
        Flight flight = flightRepository.findById(request.getFlightId())
                .orElseThrow(() -> new BadRequestException("Flight not found"));
        if (flight.getAvailableSeats() <= 0) {
            throw new BadRequestException("No seats available");
        }
        OffsetDateTime now = OffsetDateTime.now();
        if (!flight.getEstDepartureTime().isAfter(now)) {
            throw new BadRequestException("Flight is in the past or in transit");
        }
        if (!bookingRepository.findOverlappingBookings(user, flight.getEstDepartureTime(), flight.getEstArrivalTime()).isEmpty()) {
            throw new BadRequestException("Overlapping flight booking");
        }
        flight.setAvailableSeats(flight.getAvailableSeats() - 1);
        flightRepository.save(flight);
        Booking booking = new Booking();
        booking.setUser(user);
        booking.setFlight(flight);
        booking.setBookingDate(now);
        Booking saved = bookingRepository.save(booking);
        eventPublisher.publishEvent(new BookingCreatedEvent(saved));
        return saved;
    }

    public Booking getBookingById(Long id) {
        return bookingRepository.findById(id).orElseThrow(() -> new BadRequestException("Booking not found"));
    }

    public BookingResponseDTO toResponse(Booking booking) {
        return new BookingResponseDTO(
                booking.getId().toString(),
                booking.getBookingDate(),
                booking.getFlight().getId().toString(),
                booking.getFlight().getFlightNumber(),
                booking.getUser().getId().toString(),
                booking.getUser().getFirstName(),
                booking.getUser().getLastName(),
                booking.getFlight().getEstDepartureTime(),
                booking.getFlight().getEstArrivalTime()
        );
    }

    public void deleteAll() {
        bookingRepository.deleteAll();
    }
}
