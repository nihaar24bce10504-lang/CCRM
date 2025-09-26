package edu.ccrm.config;

import java.nio.file.Path;
import java.nio.file.Paths;

public class AppConfig {
    private static AppConfig instance;
    private final Path dataDirectory;
    private final Path importDirectory;
    private final Path exportDirectory;
    private final Path backupDirectory;
    private final int maxCreditsPerSemester;
    
    private AppConfig() {
        // Private constructor for singleton
        this.dataDirectory = Paths.get("data");
        this.importDirectory = dataDirectory.resolve("import");
        this.exportDirectory = dataDirectory.resolve("export");
        this.backupDirectory = dataDirectory.resolve("backup");
        this.maxCreditsPerSemester = 18;
        
        // Create directories if they don't exist
        createDirectories();
    }
    
    public static synchronized AppConfig getInstance() {
        if (instance == null) {
            instance = new AppConfig();
        }
        return instance;
    }
    
    private void createDirectories() {
        try {
            java.nio.file.Files.createDirectories(importDirectory);
            java.nio.file.Files.createDirectories(exportDirectory);
            java.nio.file.Files.createDirectories(backupDirectory);
        } catch (Exception e) {
            System.err.println("Failed to create data directories: " + e.getMessage());
        }
    }
    
    // Getters
    public Path getDataDirectory() { return dataDirectory; }
    public Path getImportDirectory() { return importDirectory; }
    public Path getExportDirectory() { return exportDirectory; }
    public Path getBackupDirectory() { return backupDirectory; }
    public int getMaxCreditsPerSemester() { return maxCreditsPerSemester; }
    
    public void reload() {
        createDirectories();
    }
}