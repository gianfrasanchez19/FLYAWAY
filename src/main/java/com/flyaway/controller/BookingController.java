package com.flyaway.controller;

import com.flyaway.dto.BookingRequest;
import com.flyaway.dto.BookingResponseDTO;
import com.flyaway.dto.NewIdDTO;
import com.flyaway.entity.Booking;
import com.flyaway.exception.BadRequestException;
import com.flyaway.service.BookingService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/flights")
public class BookingController {
    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping("/book")
    public ResponseEntity<NewIdDTO> bookFlight(@RequestBody BookingRequest request, Authentication authentication) {
        if (authentication == null || authentication.getPrincipal() == null) {
            throw new BadRequestException("Authentication required");
        }
        Long userId = (Long) authentication.getPrincipal();
        Booking saved = bookingService.bookFlight(request, userId);
        return ResponseEntity.ok(new NewIdDTO(saved.getId().toString()));
    }

    @GetMapping("/book/{id}")
    public ResponseEntity<BookingResponseDTO> getBooking(@PathVariable Long id) {
        return ResponseEntity.ok(bookingService.toResponse(bookingService.getBookingById(id)));
    }
}
