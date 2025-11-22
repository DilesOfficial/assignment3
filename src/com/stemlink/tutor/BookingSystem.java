package com.stemlink.tutor;

import com.stemlink.tutor.model.Booking;
import com.stemlink.tutor.model.Mentor;
import com.stemlink.tutor.model.Student;
import com.stemlink.tutor.model.Subject;
import com.stemlink.tutor.util.BookingValidator;
import com.stemlink.tutor.util.FeeCalculator;
import com.stemlink.tutor.constants.PlatformConstants;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class BookingSystem {
    // Store created objects (in-memory)
    private static final List<Student> students = new ArrayList<>();
    private static final List<Mentor> mentors = new ArrayList<>();
    private static final List<Subject> subjects = new ArrayList<>();
    private static final List<Booking> bookings = new ArrayList<>();

    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║   STEM Link Tutor Booking System     ║");
        System.out.println("╚════════════════════════════════════════╝\n");

        // 1. Initialize platform with subjects
        initializeSubjects();

        // 2. Register students and mentors
        registerUsers();

        // 3. Create bookings
        createBookings();

        // 4. Display system statistics
        displayStatistics();
    }

    private static void initializeSubjects() {
        System.out.println("📚 Initializing subjects...");
        subjects.add(new Subject("JAVA-01", "Core Java OOP", 40, "PROGRAMMING"));
        subjects.add(new Subject("SPR-01", "Spring Boot Basics", 32, "PROGRAMMING"));
        subjects.add(new Subject("DB-01", "Database Design", 24, "DATABASE"));
        subjects.add(new Subject("REACT-01", "React Fundamentals", 36, "WEB"));
        subjects.add(new Subject("DSA-01", "Data Structures", 48, "PROGRAMMING"));
        
        for (Subject s : subjects) {
            System.out.println("  ✅ Added: " + s);
        }
    }

    private static void registerUsers() {
        System.out.println("\n👥 Registering users...");
        
        // Students
        students.add(new Student("Alice Johnson", "alice@email.com"));
        students.add(new Student("Bob Smith", "bob@email.com"));
        students.add(new Student("Carol White", "carol@email.com"));
        
        for (Student s : students) {
            System.out.println("  👨‍🎓 Student registered: " + s);
        }
        
        System.out.println();

        // Mentors
        mentors.add(new Mentor("Dr. Sarah Ahmed", "Java", 2000.0));
        mentors.add(new Mentor("Prof. John Doe", "Spring Boot", 2500.0));
        mentors.add(new Mentor("Ms. Emily Chen", "React", 1800.0));
        
        // Set ratings manually to match sample output
        mentors.get(0).setRating(4.8);
        mentors.get(1).setRating(4.9);
        mentors.get(2).setRating(4.7);

        for (Mentor m : mentors) {
            System.out.println("  👨‍🏫 Mentor registered: " + m);
        }
    }

    private static void createBookings() {
        System.out.println("\n📅 Creating bookings...");
        
        // 1. Valid booking
        attemptBooking(
            students.get(0).getStudentId(),
            mentors.get(0).getMentorId(),
            subjects.get(0).getTitle(),
            LocalDateTime.of(2025, 12, 20, 14, 0),
            2
        );

        // 2. Valid booking
        attemptBooking(
            students.get(1).getStudentId(),
            mentors.get(1).getMentorId(),
            subjects.get(1).getTitle(),
            LocalDateTime.of(2025, 12, 18, 10, 0),
            3
        );
        
        // 3. Invalid duration (5 hours)
        attemptBooking(
            students.get(0).getStudentId(),
            mentors.get(2).getMentorId(),
            subjects.get(3).getTitle(),
            LocalDateTime.of(2025, 12, 15, 16, 0),
            5
        );
        
        // 4. Invalid time (past)
        attemptBooking(
            students.get(2).getStudentId(),
            mentors.get(0).getMentorId(),
            subjects.get(0).getTitle(),
            LocalDateTime.of(2025, 11, 10, 10, 0),
            2
        );
        
        // 5. Another valid booking
        attemptBooking(
            students.get(2).getStudentId(),
            mentors.get(2).getMentorId(),
            subjects.get(3).getTitle(),
            LocalDateTime.of(2025, 12, 25, 10, 0),
            1
        );
    }

    private static void displayStatistics() {
        System.out.println("\n📊 System Statistics");
        System.out.println("═══════════════════════════════════════");
        
        System.out.println("  Total Students: " + students.size());
        System.out.println("  Total Mentors: " + mentors.size());
        System.out.println("  Total Subjects: " + subjects.size());
        System.out.println("  Total Bookings: " + bookings.size());
        
        double totalRevenue = 0;
        double totalDuration = 0;
        
        for (Booking b : bookings) {
            double baseFee = FeeCalculator.calculateBaseFee("STANDARD", b.getDurationHours());
            double platformFee = FeeCalculator.calculatePlatformFee(baseFee);
            totalRevenue += (baseFee + platformFee);
            totalDuration += b.getDurationHours();
        }
        
        System.out.printf("  Total Revenue: LKR %,.2f%n", totalRevenue);
        
        double avgDuration = bookings.isEmpty() ? 0 : totalDuration / bookings.size();
        System.out.println("  Average Duration: " + avgDuration + " hours");
    }

    // Helper method to create and validate a booking
    private static void attemptBooking(
        String studentId,
        String mentorId,
        String subject,
        LocalDateTime scheduledTime,
        int duration
    ) {
        System.out.println("\n  Attempting booking:");
        System.out.println("    Student: " + studentId);
        System.out.println("    Mentor: " + mentorId);
        System.out.println("    Subject: " + subject);
        System.out.println("    Time: " + scheduledTime);
        System.out.println("    Duration: " + duration + " hours");

        // Validate
        if (!BookingValidator.isValidBookingTime(scheduledTime)) {
            System.out.println("    ❌ Invalid booking time (must be in future)");
            return;
        }

        if (!BookingValidator.isValidDuration(duration)) {
            System.out.println("    ❌ Invalid duration (must be 1-4 hours)");
            return;
        }

        // Create booking
        Booking booking = new Booking(studentId, mentorId, subject, scheduledTime, duration);
        bookings.add(booking);

        // Calculate fees
        double baseFee = FeeCalculator.calculateBaseFee("STANDARD", duration);
        double platformFee = FeeCalculator.calculatePlatformFee(baseFee);
        double total = baseFee + platformFee;

        System.out.println("    ✅ Booking created: " + booking.getBookingId());
        System.out.println("    💰 Fees - Base: LKR " + baseFee +
                         " | Platform: LKR " + platformFee +
                         " | Total: LKR " + total);
    }
}
