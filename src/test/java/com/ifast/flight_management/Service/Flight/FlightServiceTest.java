package com.ifast.flight_management.Service.Flight;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDateTime;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.ifast.flight_management.DTO.flight.CreateFlightRequest;
import com.ifast.flight_management.Models.Flight.FlightDO;
import com.ifast.flight_management.Repository.FlightRepository;
import com.ifast.flight_management.Util.Enum.FlightStatusEnum;
import com.ifast.flight_management.Util.Exception.DuplicateResourceException;

@ExtendWith(MockitoExtension.class)
public class FlightServiceTest {

        @Mock
        private FlightRepository flightRepository;

        @InjectMocks
        private FlightServiceImpl flightService;

        @Test
        void createFlightWithValidRequest() {

                CreateFlightRequest request = CreateFlightRequest.builder()
                                .airline("Air India")
                                .destination("New York")
                                .gate("A12")
                                .departureTime("2025-12-31T10:00:00")
                                .build();

                String expectedFlightNumber = "AINE5200";
                LocalDateTime expectedDepartureTime = LocalDateTime.of(2025, 12, 31, 10, 0);

                FlightDO expectedFlight = FlightDO.builder()
                                .flightNumber(expectedFlightNumber)
                                .airline(request.getAirline())
                                .destination(request.getDestination())
                                .gate(request.getGate())
                                .status(FlightStatusEnum.SCHEDULED)
                                .departureTime(expectedDepartureTime)
                                .build();

                // Mock dependencies
                when(flightRepository.findByFlightNumber(expectedFlightNumber)).thenReturn(Optional.empty());
                when(flightRepository.save(any(FlightDO.class))).thenReturn(expectedFlight);

                assertDoesNotThrow(() -> flightService.createFlight(request));

                verify(flightRepository, times(1)).findByFlightNumber(expectedFlightNumber);
                verify(flightRepository, times(1)).save(any(FlightDO.class));

                verify(flightRepository).save(argThat(flight -> flight.getFlightNumber().equals(expectedFlightNumber) &&
                                flight.getAirline().equals("Air India") &&
                                flight.getDestination().equals("New York") &&
                                flight.getGate().equals("A12") &&
                                flight.getStatus() == FlightStatusEnum.SCHEDULED &&
                                flight.getDepartureTime().equals(expectedDepartureTime)));
        }

        @Test
        void createFlightWithExistFlightNumber() {

                CreateFlightRequest request = CreateFlightRequest.builder()
                                .airline("Air India")
                                .destination("New York")
                                .gate("A12")
                                .departureTime("2025-12-31T10:00:00")
                                .build();

                String expectedFlightNumber = "AINE5200";
                FlightDO existingFlight = FlightDO.builder()
                                .flightNumber(expectedFlightNumber)
                                .airline("Air India")
                                .destination("New York")
                                .gate("A2")
                                .departureTime(LocalDateTime.now().plusHours(2))
                                .status(FlightStatusEnum.SCHEDULED)
                                .build();

                
                when(flightRepository.findByFlightNumber(expectedFlightNumber))
                                .thenReturn(Optional.of(existingFlight));

                DuplicateResourceException exception = assertThrows(
                                DuplicateResourceException.class,
                                () -> flightService.createFlight(request));

                assertEquals("Flight with number " + expectedFlightNumber + " already exists",
                                exception.getMessage());

                verify(flightRepository, times(1)).findByFlightNumber(expectedFlightNumber);
                verify(flightRepository, never()).save(any(FlightDO.class));
        }

        @Test
        void deleteFlightById_WithFutureFlight_ShouldDeleteSuccessfully() {
                // Arrange
                Long flightId = 1L;
                LocalDateTime futureDepartureTime = LocalDateTime.now().plusHours(2);

                FlightDO futureFlight = FlightDO.builder()
                                .id(flightId)
                                .flightNumber("AINE5200")
                                .airline("Air India")
                                .destination("New York")
                                .gate("A12")
                                .status(FlightStatusEnum.SCHEDULED)
                                .departureTime(futureDepartureTime)
                                .build();

                when(flightRepository.findById(flightId)).thenReturn(Optional.of(futureFlight));
                doNothing().when(flightRepository).delete(futureFlight);

                // Act & Assert
                assertDoesNotThrow(() -> flightService.deleteFlightById(flightId));

                verify(flightRepository, times(1)).findById(flightId);
                verify(flightRepository, times(1)).delete(futureFlight);
        }
}
