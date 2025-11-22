package com.stemlink.tutor.model;

import com.stemlink.tutor.util.IdGenerator;

public class Mentor {
    private final String mentorId;
    private String name;
    private final String specialization;
    private final double hourlyRate;
    private double rating;

    public Mentor(String name, String specialization, double hourlyRate) {
        this.name = name;
        this.specialization = specialization;
        this.hourlyRate = hourlyRate;
        this.rating = 5.0; // Default
        this.mentorId = IdGenerator.generateMentorId();
    }

    public String getMentorId() { return mentorId; }
    public String getName() { return name; }
    public String getSpecialization() { return specialization; }
    public double getHourlyRate() { return hourlyRate; }
    public double getRating() { return rating; }
    
    public void setRating(double rating) {
        this.rating = rating;
    }

    @Override
    public String toString() {
        return String.format("%s - %s (%s, LKR %.0f/hr, ⭐%.1f)", 
            mentorId, name, specialization, hourlyRate, rating);
    }
}
