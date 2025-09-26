package edu.ccrm.io;

import edu.ccrm.domain.*;
import edu.ccrm.service.StudentService;
import edu.ccrm.service.CourseService;
import edu.ccrm.config.AppConfig;

import java.io.IOException;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ImportExportService {
    private final StudentService studentService;
    private final CourseService courseService;
    private final AppConfig config;
    
    public ImportExportService(StudentService studentService, CourseService courseService) {
        this.studentService = studentService;
        this.courseService = courseService;
        this.config = AppConfig.getInstance();
    }
    
    public void importStudentsFromCSV(String filename) throws IOException {
        Path filePath = config.getImportDirectory().resolve(filename);
        List<String> lines = Files.readAllLines(filePath);
        
        for (int i = 1; i < lines.size(); i++) { // Skip header
            String line = lines.get(i);
            if (line.trim().isEmpty()) continue;
            
            String[] parts = line.split(",");
            if (parts.length >= 3) {
                String id = parts[0].trim();
                String regNo = parts[1].trim();
                String fullName = parts[2].trim();
                String email = parts.length > 3 ? parts[3].trim() : regNo + "@university.edu";
                
                Student student = new Student(id, regNo, fullName, email);
                studentService.save(student);
            }
        }
    }
    
    public void importCoursesFromCSV(String filename) throws IOException {
        Path filePath = config.getImportDirectory().resolve(filename);
        List<String> lines = Files.readAllLines(filePath);
        
        for (int i = 1; i < lines.size(); i++) {
            String line = lines.get(i);
            if (line.trim().isEmpty()) continue;
            
            String[] parts = line.split(",");
            if (parts.length >= 3) {
                String code = parts[0].trim();
                String title = parts[1].trim();
                int credits = Integer.parseInt(parts[2].trim());
                
                Course.Builder builder = new Course.Builder(code, title, credits);
                
                if (parts.length > 3) builder.instructor(parts[3].trim());
                if (parts.length > 4) builder.department(parts[4].trim());
                if (parts.length > 5) {
                    try {
                        builder.semester(Semester.valueOf(parts[5].trim().toUpperCase()));
                    } catch (IllegalArgumentException e) {
                        builder.semester(Semester.FALL);
                    }
                }
                
                courseService.save(builder.build());
            }
        }
    }
    
    public void exportStudentsToCSV(String filename) throws IOException {
        Path filePath = config.getExportDirectory().resolve(filename);
        List<String> lines = new ArrayList<>();
        lines.add("ID,RegistrationNo,FullName,Email,Status,GPA");
        
        // Stream pipeline for data processing
        String content = studentService.findAll().stream()
                .map(student -> String.format("%s,%s,%s,%s,%s,%.2f",
                        student.getId(),
                        student.getRegNo(),
                        student.getFullName(),
                        student.getEmail(),
                        student.isActive() ? "Active" : "Inactive",
                        student.calculateGPA()))
                .collect(Collectors.joining("\n"));
        
        Files.writeString(filePath, "ID,RegistrationNo,FullName,Email,Status,GPA\n" + content);
    }
    
    public void exportCoursesToCSV(String filename) throws IOException {
        Path filePath = config.getExportDirectory().resolve(filename);
        List<String> lines = new ArrayList<>();
        lines.add("Code,Title,Credits,Instructor,Department,Semester,Active");
        
        String content = courseService.findAll().stream()
                .map(course -> String.format("%s,%s,%d,%s,%s,%s,%s",
                        course.getCode(),
                        course.getTitle(),
                        course.getCredits(),
                        course.getInstructor(),
                        course.getDepartment(),
                        course.getSemester().name(),
                        course.isActive() ? "Yes" : "No"))
                .collect(Collectors.joining("\n"));
        
        Files.writeString(filePath, "Code,Title,Credits,Instructor,Department,Semester,Active\n" + content);
    }
    
    // Recursive directory size calculation
    public long calculateBackupSizeRecursive(Path directory) throws IOException {
        if (!Files.exists(directory) || !Files.isDirectory(directory)) {
            return 0;
        }
        
        try (Stream<Path> paths = Files.walk(directory)) {
            return paths.filter(Files::isRegularFile)
                       .mapToLong(this::getFileSize)
                       .sum();
        }
    }
    
    private long getFileSize(Path path) {
        try {
            return Files.size(path);
        } catch (IOException e) {
            return 0;
        }
    }
    
    // Recursive file listing by depth
    public void listFilesRecursive(Path directory, int currentDepth, int maxDepth) throws IOException {
        if (currentDepth > maxDepth || !Files.exists(directory)) {
            return;
        }
        
        try (Stream<Path> paths = Files.list(directory)) {
            paths.forEach(path -> {
                String indent = "  ".repeat(currentDepth);
                if (Files.isDirectory(path)) {
                    System.out.println(indent + "[DIR] " + path.getFileName());
                    try {
                        listFilesRecursive(path, currentDepth + 1, maxDepth);
                    } catch (IOException e) {
                        System.err.println("Error accessing directory: " + path);
                    }
                } else {
                    System.out.println(indent + "[FILE] " + path.getFileName() + 
                                     " (" + getFileSize(path) + " bytes)");
                }
            });
        }
    }
}