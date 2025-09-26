package edu.ccrm.service;

import edu.ccrm.domain.Student;
import edu.ccrm.util.exceptions.DuplicateEnrollmentException;
import java.util.*;
import java.util.stream.Collectors;

public class StudentService implements Persistable<Student>, Searchable<Student> {
    private final Map<String, Student> students = new HashMap<>();
    
    @Override
    public void save(Student student) {
        students.put(student.getId(), student);
    }
    
    @Override
    public Optional<Student> findById(String id) {
        return Optional.ofNullable(students.get(id));
    }
    
    @Override
    public List<Student> findAll() {
        return new ArrayList<>(students.values());
    }
    
    @Override
    public boolean delete(String id) {
        return students.remove(id) != null;
    }
    
    @Override
    public List<Student> search(java.util.function.Predicate<Student> predicate) {
        return students.values().stream()
                .filter(predicate)
                .collect(Collectors.toList());
    }
    
    public Optional<Student> findByRegNo(String regNo) {
        return students.values().stream()
                .filter(s -> s.getRegNo().equals(regNo))
                .findFirst();
    }
    
    public List<Student> findTopStudents(int limit) {
        return students.values().stream()
                .filter(Student::isActive)
                .sorted((s1, s2) -> Double.compare(s2.calculateGPA(), s1.calculateGPA()))
                .limit(limit)
                .collect(Collectors.toList());
    }
    
    // Polymorphism demonstration
    public void printStudentInfo(Student student) {
        System.out.println("=== Student Information ===");
        System.out.println("Role: " + student.getRole()); // Polymorphic call
        System.out.println("ID: " + student.getId());
        System.out.println("Registration No: " + student.getRegNo());
        System.out.println("Name: " + student.getFullName());
        System.out.println("Email: " + student.getEmail());
        System.out.println("GPA: " + String.format("%.2f", student.calculateGPA()));
        System.out.println("Active: " + student.isActive());
    }
}