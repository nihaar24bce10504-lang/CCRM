package edu.ccrm.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Student extends Person {
    private final String regNo;
    private final List<Enrollment> enrollments;
    
    // Static nested class for Student statistics
    public static class Statistics {
        private final int totalEnrollments;
        private final double averageGPA;
        
        public Statistics(int totalEnrollments, double averageGPA) {
            this.totalEnrollments = totalEnrollments;
            this.averageGPA = averageGPA;
        }
        
        public int getTotalEnrollments() { return totalEnrollments; }
        public double getAverageGPA() { return averageGPA; }
        
        @Override
        public String toString() {
            return String.format("Statistics{enrollments=%d, avgGPA=%.2f}", 
                totalEnrollments, averageGPA);
        }
    }
    
    public Student(String id, String regNo, String fullName, String email) {
        super(id, fullName, email);
        this.regNo = Objects.requireNonNull(regNo);
        this.enrollments = new ArrayList<>();
    }
    
    @Override
    public String getRole() {
        return "Student";
    }
    
    public String getRegNo() { return regNo; }
    public List<Enrollment> getEnrollments() { return new ArrayList<>(enrollments); }
    
    public void addEnrollment(Enrollment enrollment) {
        enrollments.add(Objects.requireNonNull(enrollment));
        this.updatedAt = LocalDateTime.now();
    }
    
    public boolean removeEnrollment(String courseCode) {
        boolean removed = enrollments.removeIf(e -> e.getCourse().getCode().equals(courseCode));
        if (removed) this.updatedAt = LocalDateTime.now();
        return removed;
    }
    
    public double calculateGPA() {
        if (enrollments.isEmpty()) return 0.0;
        
        double totalPoints = 0.0;
        int totalCredits = 0;
        
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getGrade() != null) {
                totalPoints += enrollment.getGrade().getPoints() * enrollment.getCourse().getCredits();
                totalCredits += enrollment.getCourse().getCredits();
            }
        }
        
        return totalCredits > 0 ? totalPoints / totalCredits : 0.0;
    }
    
    public Statistics getStatistics() {
        return new Statistics(enrollments.size(), calculateGPA());
    }
    
    @Override
    public String toString() {
        return String.format("Student{id='%s', regNo='%s', name='%s', email='%s', enrollments=%d}", 
            id, regNo, fullName, email, enrollments.size());
    }
}