package edu.ccrm.cli;

import edu.ccrm.domain.*;
import edu.ccrm.service.*;
import edu.ccrm.io.*;
import edu.ccrm.config.AppConfig;
import edu.ccrm.util.exceptions.*;

import java.io.IOException;
import java.util.*;
import java.util.function.Predicate;

public class Menu {
    private final Scanner scanner;
    private final StudentService studentService;
    private final CourseService courseService;
    private final EnrollmentService enrollmentService;
    private final ImportExportService importExportService;
    private final BackupService backupService;
    
    public Menu() {
        this.scanner = new Scanner(System.in);
        this.studentService = new StudentService();
        this.courseService = new CourseService();
        this.enrollmentService = new EnrollmentService(studentService, courseService);
        this.importExportService = new ImportExportService(studentService, courseService);
        this.backupService = new BackupService(importExportService);
        initializeSampleData();
    }
    
    private void initializeSampleData() {
        // Sample students
        studentService.save(new Student("S001", "2023001", "John Doe", "john.doe@university.edu"));
        studentService.save(new Student("S002", "2023002", "Jane Smith", "jane.smith@university.edu"));
        studentService.save(new Student("S003", "2023003", "Bob Johnson", "bob.johnson@university.edu"));
        
        // Sample courses using Builder pattern
        courseService.save(new Course.Builder("CS101", "Introduction to Programming", 3)
                .instructor("Dr. Smith")
                .department("Computer Science")
                .semester(Semester.FALL)
                .build());
                
        courseService.save(new Course.Builder("MATH201", "Calculus I", 4)
                .instructor("Dr. Johnson")
                .department("Mathematics")
                .semester(Semester.SPRING)
                .build());
    }
    
    public void displayMainMenu() {
        while (true) {
            System.out.println("\n=== Campus Course & Records Manager ===");
            System.out.println("1. Student Management");
            System.out.println("2. Course Management");
            System.out.println("3. Enrollment & Grading");
            System.out.println("4. Import/Export Data");
            System.out.println("5. Backup & Utilities");
            System.out.println("6. Reports & Analytics");
            System.out.println("7. Java Platform Info");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");
            
            String choice = scanner.nextLine();
            
            // Enhanced switch expression
            switch (choice) {
                case "1" -> manageStudents();
                case "2" -> manageCourses();
                case "3" -> manageEnrollments();
                case "4" -> manageImportExport();
                case "5" -> manageBackup();
                case "6" -> showReports();
                case "7" -> showJavaInfo();
                case "0" -> { 
                    System.out.println("Goodbye!");
                    return; 
                }
                default -> System.out.println("Invalid option. Please try again.");
            }
        }
    }
    
    private void manageStudents() {
        System.out.println("\n=== Student Management ===");
        System.out.println("1. List All Students");
        System.out.println("2. Add New Student");
        System.out.println("3. Update Student");
        System.out.println("4. View Student Profile");
        System.out.println("5. Deactivate Student");
        System.out.println("6. Back to Main Menu");
        System.out.print("Choose an option: ");
        
        String choice = scanner.nextLine();
        
        switch (choice) {
            case "1" -> listAllStudents();
            case "2" -> addStudent();
            case "3" -> updateStudent();
            case "4" -> viewStudentProfile();
            case "5" -> deactivateStudent();
            case "6" -> { return; }
            default -> System.out.println("Invalid option.");
        }
    }
    
    private void listAllStudents() {
        System.out.println("\n=== All Students ===");
        studentService.findAll().forEach(student -> {
            System.out.printf("ID: %s, RegNo: %s, Name: %s, GPA: %.2f%n",
                    student.getId(), student.getRegNo(), student.getFullName(), student.calculateGPA());
        });
    }
    
    private void addStudent() {
        try {
            System.out.print("Enter Student ID: ");
            String id = scanner.nextLine();
            System.out.print("Enter Registration Number: ");
            String regNo = scanner.nextLine();
            System.out.print("Enter Full Name: ");
            String name = scanner.nextLine();
            System.out.print("Enter Email: ");
            String email = scanner.nextLine();
            
            Student student = new Student(id, regNo, name, email);
            studentService.save(student);
            System.out.println("Student added successfully!");
        } catch (Exception e) {
            System.out.println("Error adding student: " + e.getMessage());
        }
    }
    
    // Other menu methods would follow similar patterns...
    
    private void showJavaInfo() {
        System.out.println("\n=== Java Platform Information ===");
        System.out.println("Java Version: " + System.getProperty("java.version"));
        System.out.println("Java Vendor: " + System.getProperty("java.vendor"));
        System.out.println("Operating System: " + System.getProperty("os.name"));
        
        System.out.println("\nJava SE vs ME vs EE:");
        System.out.println("- Java SE (Standard Edition): Desktop and server applications");
        System.out.println("- Java ME (Micro Edition): Embedded and mobile devices");
        System.out.println("- Java EE (Enterprise Edition): Enterprise-level applications");
        
        System.out.println("\nJava Architecture:");
        System.out.println("- JDK (Java Development Kit): Development tools + JRE");
        System.out.println("- JRE (Java Runtime Environment): Runtime environment + JVM");
        System.out.println("- JVM (Java Virtual Machine): Executes Java bytecode");
    }
}