package com.flyaway.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import java.time.OffsetDateTime;

@Getter
@AllArgsConstructor
public class BookingResponseDTO {
    private String id;
    private OffsetDateTime bookingDate;
    private String flightId;
    private String flightNumber;
    private String customerId;
    private String customerFirstName;
    private String customerLastName;
    private OffsetDateTime estDepartureTime;
    private OffsetDateTime estArrivalTime;
}
