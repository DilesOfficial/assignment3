package com.stemlink.tutor;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class SessionRequest {
    // Final fields
    private final String studentId;
    private final String mentorId;
    private final String subject;
    private final String sessionNotes;
    private final List<String> materialsNeeded;
    private final boolean isUrgent;
    private final LocalDateTime preferredTime;
    private final int maxStudents;

    // Private constructor
    private SessionRequest(Builder builder) {
        this.studentId = builder.studentId;
        this.mentorId = builder.mentorId;
        this.subject = builder.subject;
        this.sessionNotes = builder.sessionNotes;
        this.materialsNeeded = new ArrayList<>(builder.materialsNeeded); // Defensive copy
        this.isUrgent = builder.isUrgent;
        this.preferredTime = builder.preferredTime;
        this.maxStudents = builder.maxStudents;
    }

    // Getters only
    public String getStudentId() { return studentId; }
    public String getMentorId() { return mentorId; }
    public String getSubject() { return subject; }
    public String getSessionNotes() { return sessionNotes; }
    public List<String> getMaterialsNeeded() { return new ArrayList<>(materialsNeeded); } // Defensive copy
    public boolean isUrgent() { return isUrgent; }
    public LocalDateTime getPreferredTime() { return preferredTime; }
    public int getMaxStudents() { return maxStudents; }

    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        String timeStr = (preferredTime != null) ? preferredTime.format(fmt) : "Not specified";
        String materialsStr = (materialsNeeded.isEmpty()) ? "(none)" : materialsNeeded.toString();
        String notesStr = (sessionNotes.isEmpty()) ? "(none)" : sessionNotes;
        String typeStr = (maxStudents > 1) ? "Group (max " + maxStudents + " students)" : "Individual";
        String urgentStr = isUrgent ? "Yes" : "No";

        return String.format(
            "SessionRequest {\n" +
            "  Student: %s | Mentor: %s\n" +
            "  Subject: %s\n" +
            "  Type: %s | Urgent: %s\n" +
            "  Notes: %s\n" +
            "  Materials: %s\n" +
            "  Preferred Time: %s\n" +
            "}",
            studentId, mentorId, subject, typeStr, urgentStr, notesStr, materialsStr, timeStr
        );
    }

    // Static nested Builder class
    public static class Builder {
        // Required parameters (final)
        private final String studentId;
        private final String mentorId;
        private final String subject;

        // Optional parameters (with defaults)
        private String sessionNotes = "";
        private List<String> materialsNeeded = new ArrayList<>();
        private boolean isUrgent = false;
        private LocalDateTime preferredTime = null;
        private int maxStudents = 1;

        // Constructor with required parameters
        public Builder(String studentId, String mentorId, String subject) {
            this.studentId = studentId;
            this.mentorId = mentorId;
            this.subject = subject;
        }

        // Fluent setter methods
        public Builder sessionNotes(String notes) {
            this.sessionNotes = notes;
            return this;
        }

        public Builder materialsNeeded(List<String> materials) {
            this.materialsNeeded = materials;
            return this;
        }

        public Builder isUrgent(boolean isUrgent) {
            this.isUrgent = isUrgent;
            return this;
        }

        public Builder preferredTime(LocalDateTime time) {
            this.preferredTime = time;
            return this;
        }

        public Builder maxStudents(int maxStudents) {
            this.maxStudents = maxStudents;
            return this;
        }

        // Build with validation
        public SessionRequest build() {
            // Validation logic
            if (subject == null || subject.trim().isEmpty()) {
                throw new IllegalArgumentException("Subject cannot be empty");
            }
            
            if (maxStudents > 1 && maxStudents < 2) {
            }
            
            if (maxStudents < 1) {
                 throw new IllegalArgumentException("Max students must be at least 1");
            }
            
            // Urgent validation
            if (isUrgent && preferredTime != null) {
                if (preferredTime.isAfter(LocalDateTime.now().plusDays(7))) {
                    throw new IllegalArgumentException("Urgent sessions cannot be scheduled more than 7 days in advance");
                }
            }
            
            return new SessionRequest(this);
        }
    }
}
