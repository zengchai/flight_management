package com.ifast.flight_management.Models.Request;

import com.ifast.flight_management.Util.Enum.FlightStatusEnum;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class FilterFlightRequest {

    @Size(max = 50, message = "Airline name too long")
    private String airline;

    private FlightStatusEnum status;

}
