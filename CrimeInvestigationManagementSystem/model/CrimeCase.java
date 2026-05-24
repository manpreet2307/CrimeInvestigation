package model;

import java.util.ArrayList;

// File: model/CrimeCase.java

/**
 * CrimeCase.java
 * Core entity representing a criminal investigation.
 * Implements Manageable interface.
 * 
 * @author CIMS Development Team
 * @version 1.0
 */
public class CrimeCase implements Manageable {
    private String caseId;
    private String title;
    private String description;
    private String location;
    private String dateReported;
    private String status; // "Open", "Under Investigation", "Closed", "Solved"
    private String assignedDetectiveId;
    private ArrayList<String> suspectIds;
    private ArrayList<String> evidenceIds;

    // Default constructor
    public CrimeCase() {
        this.suspectIds = new ArrayList<>();
        this.evidenceIds = new ArrayList<>();
        this.status = "Open";
    }

    // Parameterized constructor
    public CrimeCase(String caseId, String title, String description, String location, String dateReported) {
        this();
        this.caseId = caseId;
        this.title = title;
        this.description = description;
        this.location = location;
        this.dateReported = dateReported;
    }

    @Override
    public void create() {
        System.out.println("Case " + caseId + " has been initialized.");
    }

    @Override
    public void update() {
        System.out.println("Case " + caseId + " has been updated.");
    }

    @Override
    public void delete() {
        System.out.println("Case " + caseId + " has been marked for deletion.");
    }

    @Override
    public void display() {
        System.out.println(this.toString());
    }

    public void addSuspect(String suspectId) {
        if (!suspectIds.contains(suspectId)) {
            suspectIds.add(suspectId);
        }
    }

    public void addEvidence(String evidenceId) {
        if (!evidenceIds.contains(evidenceId)) {
            evidenceIds.add(evidenceId);
        }
    }

    public void updateStatus(String newStatus) {
        this.status = newStatus;
    }

    private static int idCounter = 0;

    public static void initializeCounter(int val) {
        idCounter = val;
    }

    // Generates a unique Case ID in the format CASE-YYYY-NNN
    public static String generateCaseId() {
        idCounter++;
        return "CASE-2024-" + String.format("%03d", idCounter);
    }

    // Getters and Setters
    public String getCaseId() { return caseId; }
    public void setCaseId(String caseId) { this.caseId = caseId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getDateReported() { return dateReported; }
    public void setDateReported(String dateReported) { this.dateReported = dateReported; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getAssignedDetectiveId() { return assignedDetectiveId; }
    public void setAssignedDetectiveId(String assignedDetectiveId) { this.assignedDetectiveId = assignedDetectiveId; }

    public ArrayList<String> getSuspectIds() { return suspectIds; }
    public void setSuspectIds(ArrayList<String> suspectIds) { this.suspectIds = suspectIds; }

    public ArrayList<String> getEvidenceIds() { return evidenceIds; }
    public void setEvidenceIds(ArrayList<String> evidenceIds) { this.evidenceIds = evidenceIds; }

    @Override
    public String toString() {
        return String.format("--------------------------------------------------\n" +
                             "  CASE REPORT\n" +
                             "--------------------------------------------------\n" +
                             "  Case ID    : %s\n" +
                             "  Title      : %s\n" +
                             "  Status     : %s\n" +
                             "  Location   : %s\n" +
                             "  Date Filed : %s\n" +
                             "  Detective  : %s\n" +
                             "  Suspects   : %d registered\n" +
                             "  Evidence   : %d items collected\n" +
                             "--------------------------------------------------",
                             caseId, title, status, location, dateReported, 
                             (assignedDetectiveId != null ? assignedDetectiveId : "Not Assigned"),
                             suspectIds.size(), evidenceIds.size());
    }
}
