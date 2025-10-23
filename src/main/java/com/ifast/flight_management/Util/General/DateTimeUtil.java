package com.ifast.flight_management.Util.General;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class DateTimeUtil {

    // Standard ISO format for API
    private static final DateTimeFormatter ISO_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE_TIME;

    // Display format for UI
    private static final DateTimeFormatter DISPLAY_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    /**
     * Convert String to LocalDateTime with ISO format validation
     */
    public static LocalDateTime parseFromIsoString(String dateTimeString) {
        if (dateTimeString == null || dateTimeString.trim().isEmpty()) {
            throw new IllegalArgumentException("DateTime string cannot be null or empty");
        }

        try {
            return LocalDateTime.parse(dateTimeString, ISO_FORMATTER);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException(
                    "Invalid date time format. Expected: YYYY-MM-DDTHH:mm:ss, Received: " + dateTimeString);
        }
    }

    /**
     * Convert LocalDateTime to ISO format string
     */
    public static String formatToIsoString(LocalDateTime dateTime) {
        if (dateTime == null) {
            throw new IllegalArgumentException("LocalDateTime cannot be null");
        }
        return dateTime.format(ISO_FORMATTER);
    }

    /**
     * Format for display purposes
     */
    public static String formatForDisplay(LocalDateTime dateTime) {
        if (dateTime == null) {
            return "";
        }
        return dateTime.format(DISPLAY_FORMATTER);
    }

    /**
     * Validate if dateTime is in the future
     */
    public static void validateFutureDateTime(LocalDateTime dateTime) {
        if (dateTime == null) {
            throw new IllegalArgumentException("DateTime cannot be null");
        }

        if (!dateTime.isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException("Departure time must be in the future");
        }
    }

    /**
     * Validate if dateTime is in the past
     */
    public static void validatePastDateTime(LocalDateTime dateTime) {
        if (dateTime == null) {
            throw new IllegalArgumentException("DateTime cannot be null");
        }

        if (!dateTime.isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("DateTime must be in the past");
        }
    }

    /**
     * Combined parse and future validation
     */
    public static LocalDateTime parseAndValidateFuture(String dateTimeString) {
        LocalDateTime dateTime = parseFromIsoString(dateTimeString);
        validateFutureDateTime(dateTime);
        return dateTime;
    }
}