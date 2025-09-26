package edu.ccrm.service;

import edu.ccrm.domain.Course;
import edu.ccrm.domain.Semester;
import java.util.*;
import java.util.stream.Collectors;

public class CourseService implements Persistable<Course>, Searchable<Course> {
    private final Map<String, Course> courses = new HashMap<>();
    
    @Override
    public void save(Course course) {
        courses.put(course.getCode(), course);
    }
    
    @Override
    public Optional<Course> findById(String id) {
        return Optional.ofNullable(courses.get(id));
    }
    
    public Optional<Course> findByCode(String code) {
        return findById(code);
    }
    
    @Override
    public List<Course> findAll() {
        return new ArrayList<>(courses.values());
    }
    
    @Override
    public boolean delete(String id) {
        return courses.remove(id) != null;
    }
    
    @Override
    public List<Course> search(java.util.function.Predicate<Course> predicate) {
        return courses.values().stream()
                .filter(predicate)
                .collect(Collectors.toList());
    }
    
    // Stream API demonstrations with lambdas
    public List<Course> findByInstructor(String instructor) {
        return search(course -> course.getInstructor().equalsIgnoreCase(instructor));
    }
    
    public List<Course> findByDepartment(String department) {
        return search(course -> course.getDepartment().equalsIgnoreCase(department));
    }
    
    public List<Course> findBySemester(Semester semester) {
        return search(course -> course.getSemester() == semester);
    }
    
    public Map<String, List<Course>> groupByDepartment() {
        return courses.values().stream()
                .collect(Collectors.groupingBy(Course::getDepartment));
    }
    
    public int getTotalCredits() {
        return courses.values().stream()
                .mapToInt(Course::getCredits)
                .sum();
    }
}