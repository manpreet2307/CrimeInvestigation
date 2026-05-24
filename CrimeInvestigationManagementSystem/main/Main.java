package main;

import auth.LoginManager;
import database.DatabaseManager;
import ui.MenuManager;

// File: main/Main.java

/**
 * Main.java
 * Entry point for the Crime Investigation Management System (CIMS).
 * Initializes core components and launches the main menu loop.
 * 
 * @author CIMS Development Team
 * @version 1.0
 */
public class Main {
    public static void main(String[] args) {
        // Initialize Core Components
        DatabaseManager dbManager = new DatabaseManager();
        LoginManager loginManager = new LoginManager();
        
        // Initialize UI with references to core logic
        MenuManager menuManager = new MenuManager(loginManager, dbManager);
        
        // Launch Application
        try {
            menuManager.displayMainMenu();
        } catch (Exception e) {
            System.err.println("FATAL ERROR: The application encountered an unexpected issue.");
            e.printStackTrace();
        }
    }
}
