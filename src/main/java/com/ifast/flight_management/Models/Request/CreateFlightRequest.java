package com.ifast.flight_management.Models.Request;

import jakarta.validation.constraints.*;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CreateFlightRequest {

    @NotBlank(message = "Airline is mandatory")
    @Size(min = 2, max = 50, message = "Airline must be between 2 and 50 characters")
    private String airline;

    @NotBlank(message = "Destination is mandatory")
    @Size(min = 2, max = 100, message = "Destination must be between 2 and 100 characters")
    private String destination;

    @NotBlank(message = "Gate is mandatory")
    @Pattern(regexp = "^[A-Z]{1,2}\\d{1,3}$", message = "Invalid gate format")
    private String gate;

    @NotBlank(message = "Departure time is mandatory")
    @Pattern(regexp = "^\\d{4}-\\d{2}-\\d{2}T\\d{2}:\\d{2}:\\d{2}$", message = "Invalid date time format. Use YYYY-MM-DDTHH:mm:ss")
    private String departureTime;

}
