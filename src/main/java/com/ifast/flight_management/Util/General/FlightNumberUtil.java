package com.ifast.flight_management.Util.General;

import java.time.LocalDateTime;
import java.time.ZoneOffset;

public class FlightNumberUtil {

    public static String generateFlightNumber(String airline, String destination, LocalDateTime departureTime) {
        String prefix = airline.substring(0, 2).toUpperCase() + destination.substring(0, 2).toUpperCase();

        // Use epoch seconds for guaranteed uniqueness
        long epochSeconds = departureTime.toEpochSecond(ZoneOffset.UTC);

        // Take last 6 digits and format as 4-digit number
        int number = (int) (epochSeconds % 1000000); // Last 6 digits
        number = number % 10000; // Ensure 4 digits

        return String.format("%s%04d", prefix, number);
    }

}
