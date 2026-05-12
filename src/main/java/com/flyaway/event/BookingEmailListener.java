package com.flyaway.event;

import com.flyaway.entity.Booking;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.nio.file.Files;
import java.nio.file.Path;

@Component
public class BookingEmailListener {
    @EventListener
    public void handleBookingCreated(BookingCreatedEvent event) {
        try {
            Booking booking = event.booking();
            String content = "Hello " + booking.getUser().getFirstName() + " " + booking.getUser().getLastName() + ",\n\n" +
                    "Your booking was successful! \n\n" +
                    "The booking is for flight " + booking.getFlight().getFlightNumber() +
                    " with departure date of " + booking.getFlight().getEstDepartureTime() +
                    " and arrival date of " + booking.getFlight().getEstArrivalTime() + ".\n\n" +
                    "The booking was registered at " + booking.getBookingDate() + ".\n\n" +
                    "Bon Voyage!\nFly Away Travel\n";
            Files.writeString(Path.of("flight_booking_email_" + booking.getId() + ".txt"), content);
        } catch (Exception ignored) {
        }
    }
}
