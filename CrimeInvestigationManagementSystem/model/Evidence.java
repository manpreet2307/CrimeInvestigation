package model;

// File: model/Evidence.java

/**
 * Evidence.java
 * Represents physical or digital evidence linked to a crime case.
 * 
 * @author CIMS Development Team
 * @version 1.0
 */
public class Evidence {
    private String evidenceId;
    private String caseId;
    private String type; // e.g. "Fingerprint", "Weapon", "Document"
    private String description;
    private String collectedBy;
    private String dateCollected;
    private String location;

    // Default constructor
    public Evidence() {
    }

    // Parameterized constructor
    public Evidence(String evidenceId, String caseId, String type, String description, 
                    String collectedBy, String dateCollected, String location) {
        this.evidenceId = evidenceId;
        this.caseId = caseId;
        this.type = type;
        this.description = description;
        this.collectedBy = collectedBy;
        this.dateCollected = dateCollected;
        this.location = location;
    }

    // Getters and Setters
    public String getEvidenceId() { return evidenceId; }
    public void setEvidenceId(String evidenceId) { this.evidenceId = evidenceId; }

    public String getCaseId() { return caseId; }
    public void setCaseId(String caseId) { this.caseId = caseId; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getCollectedBy() { return collectedBy; }
    public void setCollectedBy(String collectedBy) { this.collectedBy = collectedBy; }

    public String getDateCollected() { return dateCollected; }
    public void setDateCollected(String dateCollected) { this.dateCollected = dateCollected; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    private static int idCounter = 0;

    public static void initializeCounter(int val) {
        idCounter = val;
    }

    // Generates a unique Evidence ID in the format EVD-NNN
    public static String generateEvidenceId() {
        idCounter++;
        return "EVD-" + String.format("%03d", idCounter);
    }

    @Override
    public String toString() {
        return String.format("Evidence ID: %s | Type: %s | Case ID: %s | Collected By: %s | Date: %s", 
            evidenceId, type, caseId, collectedBy, dateCollected);
    }
}
