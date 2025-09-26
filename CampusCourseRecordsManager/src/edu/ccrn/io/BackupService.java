package edu.ccrm.io;

import edu.ccrm.config.AppConfig;

import java.io.IOException;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.stream.Stream;

public class BackupService {
    private final AppConfig config;
    private final ImportExportService importExportService;
    
    public BackupService(ImportExportService importExportService) {
        this.config = AppConfig.getInstance();
        this.importExportService = importExportService;
    }
    
    public Path createBackup() throws IOException {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        Path backupPath = config.getBackupDirectory().resolve("backup_" + timestamp);
        
        Files.createDirectories(backupPath);
        
        // Copy export files to backup
        try (Stream<Path> files = Files.list(config.getExportDirectory())) {
            files.filter(Files::isRegularFile)
                 .forEach(file -> {
                     try {
                         Files.copy(file, backupPath.resolve(file.getFileName()), 
                                  StandardCopyOption.REPLACE_EXISTING);
                     } catch (IOException e) {
                         System.err.println("Failed to backup file: " + file.getFileName());
                     }
                 });
        }
        
        return backupPath;
    }
    
    public void showBackupInfo() throws IOException {
        System.out.println("=== Backup Information ===");
        
        if (!Files.exists(config.getBackupDirectory())) {
            System.out.println("No backups found.");
            return;
        }
        
        try (Stream<Path> backups = Files.list(config.getBackupDirectory())) {
            backups.filter(Files::isDirectory)
                  .forEach(backup -> {
                      try {
                          long size = importExportService.calculateBackupSizeRecursive(backup);
                          System.out.printf("Backup: %s, Size: %.2f KB%n", 
                                  backup.getFileName(), size / 1024.0);
                      } catch (IOException e) {
                          System.err.println("Error calculating backup size: " + backup);
                      }
                  });
        }
    }
}