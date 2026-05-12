package com.flyaway.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.OffsetDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private OffsetDateTime bookingDate;

    @ManyToOne(optional = false)
    private User user;

    @ManyToOne(optional = false)
    private Flight flight;
}
