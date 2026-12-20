package com.ifast.flight_management.Models.Flight;

import java.time.LocalDateTime;

import org.springframework.format.annotation.DateTimeFormat;

import com.ifast.flight_management.Util.Enum.FlightStatusEnum;

import jakarta.persistence.Column;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Flight {
    
    private Long id;
    private String flightNumber;
    private String airline;
    private String destination;
    private String gate;
    private FlightStatusEnum status;
    private LocalDateTime departureTime;
}
