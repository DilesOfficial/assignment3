package com.stemlink.tutor.util;

import java.time.LocalDateTime;

public class DateTimeFormatter {
    
    private DateTimeFormatter() {}

    private static final java.time.format.DateTimeFormatter DATE_TIME_FMT = java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
    private static final java.time.format.DateTimeFormatter DATE_LONG_FMT = java.time.format.DateTimeFormatter.ofPattern("MMMM d, yyyy");
    private static final java.time.format.DateTimeFormatter TIME_FMT = java.time.format.DateTimeFormatter.ofPattern("h:mm a");

    public static String formatDateTime(LocalDateTime dateTime) {
        return dateTime.format(DATE_TIME_FMT);
    }

    public static String formatDateLong(LocalDateTime dateTime) {
        return dateTime.format(DATE_LONG_FMT);
    }

    public static String formatTime(LocalDateTime dateTime) {
        return dateTime.format(TIME_FMT);
    }
}
