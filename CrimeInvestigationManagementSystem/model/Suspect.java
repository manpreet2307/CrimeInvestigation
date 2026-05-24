package model;

// File: model/Suspect.java

/**
 * Suspect.java
 * Represents a person under investigation for a crime.
 * 
 * @author CIMS Development Team
 * @version 1.0
 */
public class Suspect extends Person {
    private String caseId;
    private String motive;
    private String alibi;
    private String status; // "Under Investigation", "Cleared", "Arrested"

    // Default constructor
    public Suspect() {
        super();
        this.status = "Under Investigation";
    }

    // Parameterized constructor
    public Suspect(String id, String name, int age, String contactNumber, 
                   String caseId, String motive, String alibi) {
        super(id, name, age, contactNumber);
        this.caseId = caseId;
        this.motive = motive;
        this.alibi = alibi;
        this.status = "Under Investigation";
    }

    @Override
    public String getRole() {
        return "Suspect";
    }

    public void updateStatus(String newStatus) {
        this.status = newStatus;
    }

    // Getters and Setters
    public String getCaseId() { return caseId; }
    public void setCaseId(String caseId) { this.caseId = caseId; }

    public String getMotive() { return motive; }
    public void setMotive(String motive) { this.motive = motive; }

    public String getAlibi() { return alibi; }
    public void setAlibi(String alibi) { this.alibi = alibi; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    private static int idCounter = 0;

    public static void initializeCounter(int val) {
        idCounter = val;
    }

    // Generates a unique Suspect ID in the format SUS-NNN
    public static String generateSuspectId() {
        idCounter++;
        return "SUS-" + String.format("%03d", idCounter);
    }

    @Override
    public String toString() {
        return String.format("%s | Case ID: %s | Motive: %s | Status: %s", 
            super.toString(), caseId, motive, status);
    }
}
