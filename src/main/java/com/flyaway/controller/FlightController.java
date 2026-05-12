package com.flyaway.controller;

import com.flyaway.dto.FlightSearchResponseDTO;
import com.flyaway.dto.NewFlightManyRequestDTO;
import com.flyaway.dto.NewFlightManyResponseDTO;
import com.flyaway.dto.NewIdDTO;
import com.flyaway.entity.Flight;
import com.flyaway.service.FlightService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/flights")
public class FlightController {
    private final FlightService flightService;

    public FlightController(FlightService flightService) {
        this.flightService = flightService;
    }

    @PostMapping("/create")
    public ResponseEntity<NewIdDTO> createFlight(@RequestBody Flight flight) {
        Flight saved = flightService.createFlight(flight);
        return ResponseEntity.status(201).body(new NewIdDTO(saved.getId().toString()));
    }

    @PostMapping("/create-many")
    public ResponseEntity<NewFlightManyResponseDTO> createMany(@RequestBody NewFlightManyRequestDTO request) {
        return ResponseEntity.status(201).body(new NewFlightManyResponseDTO(flightService.createMany(request)));
    }

    @GetMapping("/search")
    public ResponseEntity<FlightSearchResponseDTO> searchFlights(
            @RequestParam(required = false) String flightNumber,
            @RequestParam(required = false) String airlineName,
            @RequestParam(required = false) String estDepartureTimeFrom,
            @RequestParam(required = false) String estDepartureTimeTo
    ) {
        return ResponseEntity.ok(new FlightSearchResponseDTO(
                flightService.search(flightNumber, airlineName, estDepartureTimeFrom, estDepartureTimeTo)
        ));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Flight> getFlight(@PathVariable Long id) {
        return ResponseEntity.ok(flightService.getById(id));
    }
}
