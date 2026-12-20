package com.ifast.flight_management.Service.Flight;


import org.springframework.data.domain.Page;

import com.ifast.flight_management.DTO.flight.CreateFlightRequest;
import com.ifast.flight_management.DTO.flight.UpdateFlightRequest;
import com.ifast.flight_management.Models.Flight.Flight;
import com.ifast.flight_management.Models.Flight.FlightDO;
import com.ifast.flight_management.Util.Enum.FlightStatusEnum;

public interface FlightService {

    Page<Flight> getAllFlights(int page, int size);
    Flight getFlightById(Long id);
    void createFlight(CreateFlightRequest request);
    void updateFlight(Long id, UpdateFlightRequest request);
    void deleteFlightById(Long id);
    Page<Flight> searchFlights(String flightNumber, String airline, FlightStatusEnum status, int page, int size);

}
