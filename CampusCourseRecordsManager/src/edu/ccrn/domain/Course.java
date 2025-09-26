package edu.ccrm.domain;

import java.util.Objects;

public class Course {
    private final String code;
    private final String title;
    private final int credits;
    private String instructor;
    private Semester semester;
    private String department;
    private boolean active;
    
    // Private constructor for Builder
    private Course(Builder builder) {
        this.code = builder.code;
        this.title = builder.title;
        this.credits = builder.credits;
        this.instructor = builder.instructor;
        this.semester = builder.semester;
        this.department = builder.department;
        this.active = true;
    }
    
    // Builder Pattern implementation
    public static class Builder {
        private final String code;
        private final String title;
        private final int credits;
        private String instructor = "TBA";
        private Semester semester = Semester.FALL;
        private String department = "General";
        
        public Builder(String code, String title, int credits) {
            this.code = Objects.requireNonNull(code);
            this.title = Objects.requireNonNull(title);
            this.credits = credits;
        }
        
        public Builder instructor(String instructor) {
            this.instructor = instructor;
            return this;
        }
        
        public Builder semester(Semester semester) {
            this.semester = semester;
            return this;
        }
        
        public Builder department(String department) {
            this.department = department;
            return this;
        }
        
        public Course build() {
            return new Course(this);
        }
    }
    
    // Getters and setters with encapsulation
    public String getCode() { return code; }
    public String getTitle() { return title; }
    public int getCredits() { return credits; }
    public String getInstructor() { return instructor; }
    public Semester getSemester() { return semester; }
    public String getDepartment() { return department; }
    public boolean isActive() { return active; }
    
    public void setInstructor(String instructor) {
        this.instructor = Objects.requireNonNull(instructor);
    }
    
    public void setSemester(Semester semester) {
        this.semester = Objects.requireNonNull(semester);
    }
    
    public void setDepartment(String department) {
        this.department = Objects.requireNonNull(department);
    }
    
    public void setActive(boolean active) {
        this.active = active;
    }
    
    @Override
    public String toString() {
        return String.format("Course{code='%s', title='%s', credits=%d, instructor='%s'}", 
            code, title, credits, instructor);
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Course)) return false;
        Course course = (Course) o;
        return code.equals(course.code);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(code);
    }
}