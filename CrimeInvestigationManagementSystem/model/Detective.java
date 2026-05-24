package model;

// File: model/Detective.java

/**
 * Detective.java
 * Represents a law enforcement officer assigned to cases.
 * Demonstrates Inheritance and Polymorphism.
 * 
 * @author CIMS Development Team
 * @version 1.0
 */
public class Detective extends Person {
    private String badgeNumber;
    private String specialization;
    private String assignedCaseId;
    private boolean isAvailable;
    private String username;
    private String password;

    // Default constructor
    public Detective() {
        super();
        this.isAvailable = true;
    }

    // Parameterized constructor
    public Detective(String id, String name, int age, String contactNumber, 
                     String badgeNumber, String specialization, String username, String password) {
        super(id, name, age, contactNumber);
        this.badgeNumber = badgeNumber;
        this.specialization = specialization;
        this.username = username;
        this.password = password;
        this.isAvailable = true;
    }

    @Override
    public String getRole() {
        return "Detective";
    }

    public void assignToCase(String caseId) {
        this.assignedCaseId = caseId;
        this.isAvailable = false;
    }

    public void markAvailable() {
        this.assignedCaseId = null;
        this.isAvailable = true;
    }

    // Getters and Setters
    public String getBadgeNumber() { return badgeNumber; }
    public void setBadgeNumber(String badgeNumber) { this.badgeNumber = badgeNumber; }

    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }

    public String getAssignedCaseId() { return assignedCaseId; }
    public void setAssignedCaseId(String assignedCaseId) { this.assignedCaseId = assignedCaseId; }

    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { isAvailable = available; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    private static int idCounter = 0;

    public static void initializeCounter(int val) {
        idCounter = val;
    }

    // Generates a unique Detective ID in the format DET-NNN
    public static String generateDetectiveId() {
        idCounter++;
        return "DET-" + String.format("%03d", idCounter);
    }

    @Override
    public String toString() {
        return String.format("%s | Badge: %s | Specialization: %s | Status: %s", 
            super.toString(), badgeNumber, specialization, (isAvailable ? "Available" : "Assigned to " + assignedCaseId));
    }
}
