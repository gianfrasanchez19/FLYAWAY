package com.flyaway.repository;

import com.flyaway.entity.Flight;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.OffsetDateTime;
import java.util.List;

public interface FlightRepository extends JpaRepository<Flight, Long> {
    boolean existsByFlightNumber(String flightNumber);

    @Query("""
           SELECT f FROM Flight f
           WHERE (:flightNumber IS NULL OR f.flightNumber LIKE CONCAT('%', :flightNumber, '%'))
             AND (:airlineName IS NULL OR f.airlineName LIKE CONCAT('%', :airlineName, '%'))
             AND (:fromDate IS NULL OR f.estDepartureTime >= :fromDate)
             AND (:toDate IS NULL OR f.estDepartureTime <= :toDate)
           ORDER BY f.estDepartureTime ASC, f.flightNumber ASC
           """)
    List<Flight> search(@Param("flightNumber") String flightNumber,
                        @Param("airlineName") String airlineName,
                        @Param("fromDate") OffsetDateTime fromDate,
                        @Param("toDate") OffsetDateTime toDate);
}
