package com.stemlink.tutor.util;

import java.time.LocalDateTime;

public class BookingValidator {
    // Private constructor to prevent instantiation
    private BookingValidator() {}

    public static boolean isValidBookingTime(LocalDateTime bookingTime) {
        return bookingTime.isAfter(LocalDateTime.now());
    }

    public static boolean isValidDuration(int hours) {
        return hours >= com.stemlink.tutor.constants.PlatformConstants.MIN_BOOKING_HOURS 
            && hours <= com.stemlink.tutor.constants.PlatformConstants.MAX_BOOKING_HOURS;
    }

    public static boolean isSlotAvailable(
        LocalDateTime newStart,
        LocalDateTime newEnd,
        LocalDateTime existingStart,
        LocalDateTime existingEnd
    ) {
        // Overlap condition: newStart < existingEnd && newEnd > existingStart
        return !(newStart.isBefore(existingEnd) && newEnd.isAfter(existingStart));
    }
}
