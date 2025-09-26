package edu.ccrm.service;

import edu.ccrm.domain.*;
import edu.ccrm.util.exceptions.DuplicateEnrollmentException;
import edu.ccrm.util.exceptions.MaxCreditLimitExceededException;
import edu.ccrm.config.AppConfig;

import java.util.*;
import java.util.stream.Collectors;

public class EnrollmentService {
    private final Map<String, Enrollment> enrollments = new HashMap<>();
    private final StudentService studentService;
    private final CourseService courseService;
    private final AppConfig config;
    
    public EnrollmentService(StudentService studentService, CourseService courseService) {
        this.studentService = studentService;
        this.courseService = courseService;
        this.config = AppConfig.getInstance();
    }
    
    public Enrollment enrollStudent(String studentId, String courseCode) {
        Student student = studentService.findById(studentId)
                .orElseThrow(() -> new IllegalArgumentException("Student not found: " + studentId));
        Course course = courseService.findByCode(courseCode)
                .orElseThrow(() -> new IllegalArgumentException("Course not found: " + courseCode));
        
        // Check for duplicate enrollment
        if (isEnrolled(studentId, courseCode)) {
            throw new DuplicateEnrollmentException(studentId, courseCode);
        }
        
        // Check credit limit
        validateCreditLimit(student, course);
        
        String enrollmentId = UUID.randomUUID().toString();
        Enrollment enrollment = new Enrollment(enrollmentId, student, course);
        enrollments.put(enrollmentId, enrollment);
        student.addEnrollment(enrollment);
        
        return enrollment;
    }
    
    private boolean isEnrolled(String studentId, String courseCode) {
        return enrollments.values().stream()
                .anyMatch(e -> e.getStudent().getId().equals(studentId) && 
                              e.getCourse().getCode().equals(courseCode));
    }
    
    private void validateCreditLimit(Student student, Course newCourse) {
        int currentCredits = student.getEnrollments().stream()
                .mapToInt(e -> e.getCourse().getCredits())
                .sum();
        
        int totalCredits = currentCredits + newCourse.getCredits();
        if (totalCredits > config.getMaxCreditsPerSemester()) {
            throw new MaxCreditLimitExceededException(totalCredits, config.getMaxCreditsPerSemester());
        }
    }
    
    public boolean unenrollStudent(String studentId, String courseCode) {
        Optional<Enrollment> enrollment = enrollments.values().stream()
                .filter(e -> e.getStudent().getId().equals(studentId) && 
                            e.getCourse().getCode().equals(courseCode))
                .findFirst();
        
        if (enrollment.isPresent()) {
            enrollments.remove(enrollment.get().getId());
            enrollment.get().getStudent().removeEnrollment(courseCode);
            return true;
        }
        return false;
    }
    
    public boolean assignGrade(String enrollmentId, Grade grade) {
        Enrollment enrollment = enrollments.get(enrollmentId);
        if (enrollment != null) {
            enrollment.assignGrade(grade);
            return true;
        }
        return false;
    }
    
    public List<Enrollment> getStudentEnrollments(String studentId) {
        return enrollments.values().stream()
                .filter(e -> e.getStudent().getId().equals(studentId))
                .collect(Collectors.toList());
    }
    
    public List<Enrollment> getCourseEnrollments(String courseCode) {
        return enrollments.values().stream()
                .filter(e -> e.getCourse().getCode().equals(courseCode))
                .collect(Collectors.toList());
    }
    
    // Recursive method to calculate total credits for a student
    public int calculateTotalCreditsRecursive(String studentId, int depth) {
        if (depth > 3) return 0; // Prevent infinite recursion
        
        List<Enrollment> studentEnrollments = getStudentEnrollments(studentId);
        int totalCredits = studentEnrollments.stream()
                .mapToInt(e -> e.getCourse().getCredits())
                .sum();
        
        // Demonstrate recursion by simulating related calculations
        if (depth < 2) {
            totalCredits += calculateTotalCreditsRecursive(studentId, depth + 1) / 2;
        }
        
        return totalCredits;
    }
}