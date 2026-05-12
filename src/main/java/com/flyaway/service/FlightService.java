package com.flyaway.service;

import com.flyaway.dto.NewFlightManyRequestDTO;
import com.flyaway.entity.Flight;
import com.flyaway.exception.BadRequestException;
import com.flyaway.repository.FlightRepository;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Objects;

@Service
public class FlightService {
    private final FlightRepository flightRepository;

    public FlightService(FlightRepository flightRepository) {
        this.flightRepository = flightRepository;
    }

    public Flight createFlight(Flight flight) {
        validateFlight(flight);
        if (flightRepository.existsByFlightNumber(flight.getFlightNumber())) {
            throw new BadRequestException("Flight number already exists");
        }
        return flightRepository.save(flight);
    }

    public List<String> createMany(NewFlightManyRequestDTO request) {
        if (request == null || request.getInputs() == null || request.getInputs().isEmpty()) {
            throw new BadRequestException("Flights are required");
        }
        return request.getInputs().stream().map(this::createFlight).map(f -> f.getId().toString()).toList();
    }

    public Flight getById(Long id) {
        return flightRepository.findById(id).orElseThrow(() -> new BadRequestException("Flight not found"));
    }

    public List<Flight> search(String flightNumber, String airlineName, String from, String to) {
        OffsetDateTime fromDate = parseOptionalDate(from);
        OffsetDateTime toDate = parseOptionalDate(to);
        return flightRepository.search(emptyToNull(flightNumber), emptyToNull(airlineName), fromDate, toDate);
    }

    public void deleteAll() {
        flightRepository.deleteAll();
    }

    private void validateFlight(Flight flight) {
        if (flight == null || isBlank(flight.getAirlineName()) || isBlank(flight.getFlightNumber())
                || flight.getEstDepartureTime() == null || flight.getEstArrivalTime() == null
                || flight.getAvailableSeats() == null) {
            throw new BadRequestException("Mandatory flight fields are required");
        }
        if (!flight.getFlightNumber().matches("^[A-Z]{2,3}[0-9]{3}$")) {
            throw new BadRequestException("Invalid flight number");
        }
        if (!flight.getEstDepartureTime().isBefore(flight.getEstArrivalTime())) {
            throw new BadRequestException("Departure must be before arrival");
        }
        if (flight.getAvailableSeats() <= 0) {
            throw new BadRequestException("Available seats must be greater than zero");
        }
    }

    private OffsetDateTime parseOptionalDate(String value) {
        if (isBlank(value)) return null;
        try {
            return OffsetDateTime.parse(value);
        } catch (Exception e) {
            throw new BadRequestException("Invalid date");
        }
    }

    private String emptyToNull(String value) {
        return isBlank(value) ? null : value;
    }

    private boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}
