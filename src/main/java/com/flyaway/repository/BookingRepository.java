package com.flyaway.repository;

import com.flyaway.entity.Booking;
import com.flyaway.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.OffsetDateTime;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    @Query("""
           SELECT b FROM Booking b
           WHERE b.user = :user
             AND b.flight.estDepartureTime < :newArrival
             AND b.flight.estArrivalTime > :newDeparture
           """)
    List<Booking> findOverlappingBookings(@Param("user") User user,
                                          @Param("newDeparture") OffsetDateTime newDeparture,
                                          @Param("newArrival") OffsetDateTime newArrival);
}
