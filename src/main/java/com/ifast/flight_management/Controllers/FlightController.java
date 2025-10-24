package com.ifast.flight_management.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ifast.flight_management.Models.General.GeneralResponse;
import com.ifast.flight_management.Models.Request.CreateFlightRequest;
import com.ifast.flight_management.Models.Request.UpdateFlightRequest;
import com.ifast.flight_management.Service.Flight.FlightService;
import com.ifast.flight_management.Util.Enum.FlightStatusEnum;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/flights")
public class FlightController {

    @Autowired
    FlightService flightService;

    @GetMapping("/getall")
    public ResponseEntity<?> getAllFlights(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(GeneralResponse.success(flightService.getAllFlights(page, size)));
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<?> getFlightById(@PathVariable Long id) {
        return ResponseEntity.ok(GeneralResponse.success(flightService.getFlightById(id)));
    }

    @PostMapping("/create")
    public ResponseEntity<?> createFlight(@Valid @RequestBody CreateFlightRequest request) {
        flightService.createFlight(request);
        return ResponseEntity.ok(GeneralResponse.success("Flight created successfully"));
    }

    @PatchMapping("/update/{id}")
    public ResponseEntity<?> updateFlightInformation(@PathVariable Long id,@Valid @RequestBody UpdateFlightRequest request) {
        flightService.updateFlight(id, request);
        return ResponseEntity.ok(GeneralResponse.success("Flight updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteFlight(@PathVariable Long id) {
        flightService.deleteFlightById(id);
        return ResponseEntity.ok(GeneralResponse.success("Flight deleted successfully"));
    }

    @GetMapping("/search")
    public ResponseEntity<?> searchFlights(
            @RequestParam(required = false) String flightNumber,
            @RequestParam(required = false) String airline,
            @RequestParam(required = false) FlightStatusEnum status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity
                .ok(GeneralResponse.success(flightService.searchFlights(flightNumber, airline, status, page, size)));
    }
}
