package edu.ccrm;

import edu.ccrm.cli.Menu;
import edu.ccrm.config.AppConfig;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Campus Course & Records Manager ===");
        System.out.println("Initializing application...");
        
        // Singleton pattern demonstration
        AppConfig config = AppConfig.getInstance();
        System.out.println("Data directory: " + config.getDataDirectory().toAbsolutePath());
        
        // Exception handling demonstration
        try {
            Menu menu = new Menu();
            menu.displayMainMenu();
        } catch (Exception e) {
            System.err.println("Fatal error: " + e.getMessage());
            e.printStackTrace();
            System.exit(1);
        }
        
        // Assertion demonstration
        assert config != null : "AppConfig should not be null";
        System.out.println("Application shutdown completed.");
    }
}