package com.ifast.flight_management.Service.Flight;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.PageRequest;

import com.ifast.flight_management.DTO.flight.CreateFlightRequest;
import com.ifast.flight_management.DTO.flight.UpdateFlightRequest;
import com.ifast.flight_management.Models.Flight.Flight;
import com.ifast.flight_management.Models.Flight.FlightDO;
import com.ifast.flight_management.Repository.FlightRepository;
import com.ifast.flight_management.Util.Enum.FlightStatusEnum;
import com.ifast.flight_management.Util.Exception.DuplicateResourceException;
import com.ifast.flight_management.Util.Exception.NotFoundResourceException;
import com.ifast.flight_management.Util.General.DateTimeUtil;
import com.ifast.flight_management.Util.General.FlightNumberUtil;

import jakarta.transaction.Transactional;

public class FlightServiceImpl implements FlightService {

    @Autowired
    FlightRepository flightRepository;

    @Override
    public Page<Flight> getAllFlights(int page, int size) {
        Pageable pageable = PageRequest.of(page, size,
                Sort.by(Sort.Direction.DESC, "departureTime"));
        return flightRepository.findAll(pageable).map(this::flightDOToFlight);
    }

    private FlightDO getFlightDOById(Long id) {
        return flightRepository.findById(id)
                .orElseThrow(() -> new NotFoundResourceException("Flight with id " + id + " not found"));
    }

    @Override
    public Flight getFlightById(Long id) {
        return flightDOToFlight(flightRepository.findById(id)
                .orElseThrow(() -> new NotFoundResourceException("Flight with id " + id + " not found")));
    }

    private Flight flightDOToFlight(FlightDO flightDO) {
        return Flight.builder()
                .id(flightDO.getId())
                .flightNumber(flightDO.getFlightNumber())
                .airline(flightDO.getAirline())
                .destination(flightDO.getDestination())
                .gate(flightDO.getGate())
                .status(flightDO.getStatus())
                .departureTime(flightDO.getDepartureTime())
                .build();
    }

    @Override
    public void createFlight(CreateFlightRequest request) {

        LocalDateTime departureTime = DateTimeUtil.parseAndValidateFuture(request.getDepartureTime());

        String flightNumber = FlightNumberUtil.generateFlightNumber(
                request.getAirline(),
                request.getDestination(),
                departureTime);

        if (flightRepository.findByFlightNumber(flightNumber).isPresent()) {
            throw new DuplicateResourceException("Flight with number " + flightNumber + " already exists");
        }

        flightRepository.save(FlightDO.builder()
                .flightNumber(flightNumber)
                .airline(request.getAirline())
                .destination(request.getDestination())
                .gate(request.getGate())
                .status(FlightStatusEnum.SCHEDULED)
                .departureTime(departureTime)
                .build());
    }

    @Override
    @Transactional
    public void updateFlight(Long id, UpdateFlightRequest request) {

        FlightDO existingFlight = getFlightDOById(id);

        if (existingFlight.getStatus() == FlightStatusEnum.CANCELLED) {
            throw new IllegalStateException("Cannot update a flight that has been cancelled");
        } else if (existingFlight.getStatus() == FlightStatusEnum.LANDED) {
            throw new IllegalStateException("Cannot update a flight that has already landed");
        }

        if (request.getGate() != null) {
            existingFlight.setGate(request.getGate());
        }

        if (request.getStatus() != null) {
            existingFlight.setStatus(request.getStatus());
        }

        if (request.getDepartureTime() != null && request.getStatus() != FlightStatusEnum.LANDED) {
            LocalDateTime newDepartureTime = DateTimeUtil.parseAndValidateFuture(request.getDepartureTime());
            existingFlight.setDepartureTime(newDepartureTime);
        }
       
        flightRepository.save(existingFlight);
    }

    @Override
    public void deleteFlightById(Long id) {
        FlightDO existingFlight = getFlightDOById(id);
        if (existingFlight.getDepartureTime().isBefore(LocalDateTime.now())
                && existingFlight.getStatus() != FlightStatusEnum.CANCELLED) {
            throw new IllegalStateException("Cannot delete a flight that has already departed");
        }

        flightRepository.delete(existingFlight);
    }

    @Override
    public Page<Flight> searchFlights(String flightNumber, String airline, FlightStatusEnum status, int page,
            int size) {
        Pageable pageRequest = PageRequest.of(page, size,
                Sort.by(Sort.Direction.DESC, "departureTime"));

        return flightRepository.findByFilters(flightNumber, airline, status, pageRequest)
                .map(this::flightDOToFlight);
                
    }

}
