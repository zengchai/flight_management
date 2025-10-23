package com.ifast.flight_management.Models.Request;

import java.time.LocalDateTime;

import com.ifast.flight_management.Util.Enum.FlightStatusEnum;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class UpdateFlightRequest {

    private String gate;
    private FlightStatusEnum status;

    @Pattern(regexp = "^\\d{4}-\\d{2}-\\d{2}T\\d{2}:\\d{2}:\\d{2}$", message = "Invalid date time format. Use YYYY-MM-DDTHH:mm:ss")
    private String departureTime;

}
