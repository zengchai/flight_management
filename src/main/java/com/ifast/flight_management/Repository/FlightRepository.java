package com.ifast.flight_management.Repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ifast.flight_management.Models.Flight.FlightDO;
import com.ifast.flight_management.Util.Enum.FlightStatusEnum;

@Repository
public interface FlightRepository extends JpaRepository<FlightDO, Long> {

        Optional<FlightDO> findByFlightNumber(String flightNumber);

        @Query("SELECT f FROM Flight f WHERE " +
                        "(:flightNumber IS NULL OR LOWER(f.flightNumber) LIKE LOWER(CONCAT('%', :flightNumber, '%'))) AND " +
                        "(:airline IS NULL OR LOWER(f.airline) LIKE LOWER(CONCAT('%', :airline, '%'))) AND " +
                        "(:status IS NULL OR f.status = :status)")
        Page<FlightDO> findByFilters(
                        @Param("flightNumber") String flightNumber,
                        @Param("airline") String airline,
                        @Param("status") FlightStatusEnum status,
                        Pageable pageable);
}
