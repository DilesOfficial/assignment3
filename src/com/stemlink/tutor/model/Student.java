package com.stemlink.tutor.model;

import com.stemlink.tutor.util.IdGenerator;

public class Student {
    private final String studentId;
    private String name;
    private String email;
    
    private static int totalStudents = 0;

    public Student(String name, String email) {
        this.name = name;
        this.email = email;
        this.studentId = IdGenerator.generateStudentId();
        totalStudents++;
    }

    public String getStudentId() { return studentId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    
    public static int getTotalStudents() {
        return totalStudents;
    }

    @Override
    public String toString() {
        return String.format("%s - %s", studentId, name);
    }
}
