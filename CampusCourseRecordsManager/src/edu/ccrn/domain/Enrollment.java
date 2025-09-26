package edu.ccrm.domain;

import java.time.LocalDateTime;
import java.util.Objects;

public class Enrollment {
    private final String id;
    private final Student student;
    private final Course course;
    private Grade grade;
    private final LocalDateTime enrolledAt;
    private LocalDateTime gradedAt;
    
    public Enrollment(String id, Student student, Course course) {
        this.id = Objects.requireNonNull(id);
        this.student = Objects.requireNonNull(student);
        this.course = Objects.requireNonNull(course);
        this.grade = null;
        this.enrolledAt = LocalDateTime.now();
    }
    
    public String getId() { return id; }
    public Student getStudent() { return student; }
    public Course getCourse() { return course; }
    public Grade getGrade() { return grade; }
    public LocalDateTime getEnrolledAt() { return enrolledAt; }
    public LocalDateTime getGradedAt() { return gradedAt; }
    
    public void assignGrade(Grade grade) {
        this.grade = Objects.requireNonNull(grade);
        this.gradedAt = LocalDateTime.now();
    }
    
    public boolean isGraded() {
        return grade != null;
    }
    
    @Override
    public String toString() {
        return String.format("Enrollment{student='%s', course='%s', grade=%s}", 
            student.getRegNo(), course.getCode(), grade != null ? grade : "Not Graded");
    }
}