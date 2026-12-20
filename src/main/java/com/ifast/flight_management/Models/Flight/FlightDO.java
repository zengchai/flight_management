package com.ifast.flight_management.Models.Flight;

import java.time.LocalDateTime;

import org.springframework.format.annotation.DateTimeFormat;

import com.ifast.flight_management.Util.Enum.FlightStatusEnum;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FlightDO {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Flight number is mandatory")
    @Pattern(regexp = "^[A-Z]{2,4}\\d{3,5}$", message = "Flight number must be 2-4 uppercase letters followed by 3-5 digits")
    @Column(unique = true, nullable = false)
    private String flightNumber;

    @NotBlank(message = "Airline is mandatory")
    @Size(min = 2, max = 50, message = "Airline must be between 2 and 50 characters")
    private String airline;

    @NotBlank(message = "Destination is mandatory")
    @Size(min = 2, max = 100, message = "Destination must be between 2 and 100 characters")
    private String destination;

    @NotBlank(message = "Gate is mandatory")
    @Pattern(regexp = "^[A-Z]{1,2}\\d{1,3}$", message = "Invalid gate format")
    private String gate;

    @Enumerated(EnumType.STRING)
    @NotNull(message = "Status is mandatory")
    private FlightStatusEnum status;

    @NotNull(message = "Departure time is mandatory")
    @Future(message = "Departure time must be in the future")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    private LocalDateTime departureTime;

}
