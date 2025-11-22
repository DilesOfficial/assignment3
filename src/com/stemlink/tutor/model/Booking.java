package com.stemlink.tutor.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

public final class Booking {
    private final String bookingId;
    private final String studentId;
    private final String mentorId;
    private final String subject;
    private final LocalDateTime scheduledTime;
    private final int durationHours;
    private final LocalDateTime createdAt;
    private final String status;

    private static int bookingCounter = 1;

    public Booking(String studentId, String mentorId, String subject, LocalDateTime scheduledTime, int durationHours) {
        this.studentId = studentId;
        this.mentorId = mentorId;
        this.subject = subject;
        this.scheduledTime = scheduledTime;
        this.durationHours = durationHours;
        this.createdAt = LocalDateTime.now();
        this.status = "PENDING";
        
        // Auto-generate ID using IdGenerator
        this.bookingId = com.stemlink.tutor.util.IdGenerator.generateBookingId();
    }

    public String getBookingId() { return bookingId; }
    public String getStudentId() { return studentId; }
    public String getMentorId() { return mentorId; }
    public String getSubject() { return subject; }
    public LocalDateTime getScheduledTime() { return scheduledTime; }
    public int getDurationHours() { return durationHours; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public String getStatus() { return status; }

    public String getBookingDetails() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        DateTimeFormatter createdFmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        
        return String.format(
            "Booking ID: %s\n" +
            "Student: %s | Mentor: %s\n" +
            "Subject: %s\n" +
            "Scheduled: %s\n" +
            "Duration: %d hours\n" +
            "Status: %s\n" +
            "Created: %s",
            bookingId, studentId, mentorId, subject, 
            scheduledTime.format(fmt), durationHours, status, createdAt.format(createdFmt)
        );
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Booking booking = (Booking) o;
        return Objects.equals(bookingId, booking.bookingId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bookingId);
    }
}
