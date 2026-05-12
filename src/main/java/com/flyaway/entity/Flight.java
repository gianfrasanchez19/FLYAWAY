package com.flyaway.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.OffsetDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Flight {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String airlineName;

    @Column(unique = true, nullable = false)
    private String flightNumber;

    @Column(nullable = false)
    private OffsetDateTime estDepartureTime;

    @Column(nullable = false)
    private OffsetDateTime estArrivalTime;

    @Column(nullable = false)
    private Integer availableSeats;
}
