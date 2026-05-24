package ui;

import auth.*;
import database.*;
import model.*;
import exceptions.*;
import java.util.*;

// File: ui/MenuManager.java

/**
 * MenuManager.java
 * Handles all console interactions, menus, and user input validation.
 * 
 * @author CIMS Development Team
 * @version 1.0
 */
public class MenuManager {
    private Scanner scanner;
    private LoginManager loginManager;
    private DatabaseManager dbManager;
    private ArrayList<CrimeCase> cases;
    private ArrayList<Suspect> suspects;
    private ArrayList<Detective> detectives;
    private ArrayList<Evidence> evidenceList;
    private int loginAttempts = 0;
    private static final int MAX_ATTEMPTS = 3;

    public MenuManager(LoginManager loginManager, DatabaseManager dbManager) {
        this.scanner = new Scanner(System.in);
        this.loginManager = loginManager;
        this.dbManager = dbManager;
        loadData();
    }

    private void loadData() {
        this.cases = dbManager.loadCases();
        this.suspects = dbManager.loadSuspects();
        this.detectives = dbManager.loadDetectives();
        this.evidenceList = dbManager.loadEvidence();
        
        // Initialize ID counters based on highest existing IDs
        int maxCaseId = 0;
        for (CrimeCase c : cases) {
            String id = c.getCaseId();
            if (id != null && id.startsWith("CASE-2024-")) {
                try {
                    int num = Integer.parseInt(id.substring(10));
                    if (num > maxCaseId) maxCaseId = num;
                } catch (NumberFormatException e) {
                }
            }
        }
        CrimeCase.initializeCounter(maxCaseId);
        
        int maxSuspectId = 0;
        for (Suspect s : suspects) {
            String id = s.getId();
            if (id != null && id.startsWith("SUS-")) {
                try {
                    int num = Integer.parseInt(id.substring(4));
                    if (num > maxSuspectId) maxSuspectId = num;
                } catch (NumberFormatException e) {
                }
            }
        }
        Suspect.initializeCounter(maxSuspectId);
        
        int maxEvidenceId = 0;
        for (Evidence ev : evidenceList) {
            String id = ev.getEvidenceId();
            if (id != null && id.startsWith("EVD-")) {
                try {
                    int num = Integer.parseInt(id.substring(4));
                    if (num > maxEvidenceId) maxEvidenceId = num;
                } catch (NumberFormatException e) {
                }
            }
        }
        Evidence.initializeCounter(maxEvidenceId);

        int maxDetectiveId = 0;
        for (Detective d : detectives) {
            String id = d.getId();
            if (id != null && id.startsWith("DET-")) {
                try {
                    int num = Integer.parseInt(id.substring(4));
                    if (num > maxDetectiveId) maxDetectiveId = num;
                } catch (NumberFormatException e) {
                }
            }
        }
        Detective.initializeCounter(maxDetectiveId);

        // Sync detectives with LoginManager
        for (Detective d : detectives) {
            loginManager.addDetective(d);
        }
    }

    public void displayMainMenu() {
        while (true) {
            printHeader("CRIME INVESTIGATION MANAGEMENT SYSTEM");
            System.out.println("  [1] Login as Admin");
            System.out.println("  [2] Login as Detective");
            System.out.println("  [0] Exit");
            printDivider();
            
            int choice;
            try {
                choice = getValidatedInt("Choose an option: ", 0, 2);
            } catch (InvalidInputException e) {
                System.out.println(e.getMessage());
                continue;
            }
            
            if (choice == 0) {
                dbManager.saveCases(cases);
                dbManager.saveSuspects(suspects);
                dbManager.saveDetectives(detectives);
                dbManager.saveEvidence(evidenceList);
                System.out.println("Data saved. Goodbye!");
                break;
            }
            
            handleLogin(choice == 1 ? "Admin" : "Detective");
        }
    }

    private void handleLogin(String role) {
        if (loginAttempts >= MAX_ATTEMPTS) {
            System.out.println("ERROR: System Locked due to multiple failed attempts. Please restart.");
            return;
        }

        System.out.print("Username: ");
        String user = scanner.nextLine();
        System.out.print("Password: ");
        String pass = scanner.nextLine();
        
        try {
            if (loginManager.login(user, pass, role)) {
                System.out.println("\nSUCCESS: Welcome, " + loginManager.getCurrentUser() + "!");
                loginAttempts = 0; // Reset on success
                if (role.equals("Admin")) {
                    displayAdminMenu();
                } else {
                    displayDetectiveMenu();
                }
            } else {
                loginAttempts++;
                throw new AuthenticationException();
            }
        } catch (AuthenticationException e) {
            System.out.println(e.getMessage() + " (Attempts: " + loginAttempts + "/" + MAX_ATTEMPTS + ")");
            pressEnterToContinue();
        }
    }

    private void displayAdminMenu() {
        while (loginManager.isLoggedIn()) {
            printHeader("ADMIN PANEL");
            System.out.println("[1]  Create New Crime Case");
            System.out.println("[2]  View All Cases");
            System.out.println("[3]  Search Case by ID");
            System.out.println("[4]  Search Case by Title");
            System.out.println("[5]  Update Case Status");
            System.out.println("[6]  Assign Detective to Case");
            System.out.println("[7]  Add Suspect to Case");
            System.out.println("[8]  Update Suspect Status");
            System.out.println("[9]  Add Evidence to Case");
            System.out.println("[10] View Evidence by Case");
            System.out.println("[11] Add New Detective");
            System.out.println("[12] View All Detectives");
            System.out.println("[13] View All Open Cases");
            System.out.println("[14] View All Solved Cases");
            System.out.println("[15] View Full Case Report");
            System.out.println("[16] View Detective Workload");
            System.out.println("[0]  Logout");
            printDivider();
            
            int choice;
            try {
                choice = getValidatedInt("Choice: ", 0, 16);
            } catch (InvalidInputException e) {
                System.out.println(e.getMessage());
                continue;
            }
            if (choice == 0) {
                loginManager.logout();
                break;
            }
            handleAdminAction(choice);
        }
    }

    private void displayDetectiveMenu() {
        while (loginManager.isLoggedIn()) {
            printHeader("DETECTIVE PANEL");
            System.out.println("[1] View My Assigned Cases");
            System.out.println("[2] View All Cases (Read Only)");
            System.out.println("[3] Add Evidence to My Case");
            System.out.println("[4] View Evidence by Case");
            System.out.println("[5] Search Suspect by Name");
            System.out.println("[6] Update Case Status");
            System.out.println("[0] Logout");
            printDivider();
            
            int choice;
            try {
                choice = getValidatedInt("Choice: ", 0, 6);
            } catch (InvalidInputException e) {
                System.out.println(e.getMessage());
                continue;
            }
            if (choice == 0) {
                loginManager.logout();
                break;
            }
            handleDetectiveAction(choice);
        }
    }

    private void handleAdminAction(int choice) {
        try {
            switch (choice) {
                case 1: createNewCase(); break;
                case 2: viewAllCases(); break;
                case 3: searchCaseById(); break;
                case 4: searchCaseByTitle(); break;
                case 5: updateCaseStatus(); break;
                case 6: assignDetectiveToCase(); break;
                case 7: addSuspect(); break;
                case 8: updateSuspectStatus(); break;
                case 9: addEvidence(); break;
                case 10: viewEvidenceByCase(); break;
                case 11: addDetective(); break;
                case 12: viewAllDetectives(); break;
                case 13: viewFilteredCases("Open"); break;
                case 14: viewFilteredCases("Solved"); break;
                case 15: viewFullCaseReport(); break;
                case 16: viewDetectiveWorkload(); break;
            }
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }
        pressEnterToContinue();
    }

    private void handleDetectiveAction(int choice) {
        try {
            switch (choice) {
                case 1: viewMyCases(); break;
                case 2: viewAllCases(); break;
                case 3: addEvidence(); break;
                case 4: viewEvidenceByCase(); break;
                case 5: searchSuspectByName(); break;
                case 6: updateCaseStatus(); break;
            }
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }
        pressEnterToContinue();
    }

    // --- Core Logic Methods ---

    private void createNewCase() throws InvalidInputException {
        printHeader("CREATE NEW CASE");
        String title = getValidatedInput("Case Title (min 5 chars): ", ".{5,}");
        String desc = getValidatedInput("Description: ", ".+");
        String loc = getValidatedInput("Location: ", ".+");
        String date = getValidatedInput("Date (YYYY-MM-DD): ", "\\d{4}-\\d{2}-\\d{2}");
        
        String id = CrimeCase.generateCaseId();
        CrimeCase c = new CrimeCase(id, title, desc, loc, date);
        cases.add(c);
        dbManager.saveRecord(c);
        System.out.println("Case created successfully: " + id);
    }

    private void viewAllCases() {
        printHeader("ALL CRIME CASES");
        if (cases.isEmpty()) {
            System.out.println("No cases registered.");
            return;
        }
        for (CrimeCase c : cases) {
            System.out.println(c.getCaseId() + " | " + c.getTitle() + " | [" + c.getStatus() + "]");
        }
    }

    private void searchCaseById() throws CaseNotFoundException {
        System.out.print("Enter Case ID (e.g. CASE-2024-001): ");
        String id = scanner.nextLine();
        CrimeCase c = findCaseById(id);
        if (c == null) throw new CaseNotFoundException(id);
        System.out.println(c);
    }

    private void searchCaseByTitle() {
        System.out.print("Enter Title Keyword: ");
        String keyword = scanner.nextLine().toLowerCase();
        boolean found = false;
        for (CrimeCase c : cases) {
            if (c.getTitle().toLowerCase().contains(keyword)) {
                System.out.println(c);
                found = true;
            }
        }
        if (!found) System.out.println("No cases matching '" + keyword + "' found.");
    }

    private void updateCaseStatus() throws CaseNotFoundException, InvalidInputException {
        System.out.print("Enter Case ID to update: ");
        String id = scanner.nextLine();
        CrimeCase c = findCaseById(id);
        if (c == null) throw new CaseNotFoundException(id);
        
        // Authorization check: If logged in as detective, can only update status of assigned case
        if (loginManager.getCurrentRole().equalsIgnoreCase("Detective")) {
            String myId = loginManager.getCurrentUserId();
            if (c.getAssignedDetectiveId() == null || !c.getAssignedDetectiveId().equalsIgnoreCase(myId)) {
                System.out.println("ACCESS DENIED: You can only update status for cases assigned to you.");
                return;
            }
        }
        
        System.out.println("Current Status: " + c.getStatus());
        System.out.println("New Status Options: [1] Open [2] Under Investigation [3] Closed [4] Solved");
        int opt = getValidatedInt("Choose option: ", 1, 4);
        String[] statuses = {"Open", "Under Investigation", "Closed", "Solved"};
        String newStatus = statuses[opt-1];
        c.setStatus(newStatus);
        
        // If status is Closed or Solved, free the assigned detective
        if (newStatus.equalsIgnoreCase("Closed") || newStatus.equalsIgnoreCase("Solved")) {
            if (c.getAssignedDetectiveId() != null) {
                Detective d = findDetectiveById(c.getAssignedDetectiveId());
                if (d != null) {
                    d.markAvailable();
                    dbManager.saveRecord(d);
                }
            }
        }
        
        dbManager.saveRecord(c);
        System.out.println("Status updated successfully.");
    }

    private void assignDetectiveToCase() throws CaseNotFoundException {
        System.out.print("Enter Case ID: ");
        String cid = scanner.nextLine();
        CrimeCase c = findCaseById(cid);
        if (c == null) throw new CaseNotFoundException(cid);
        
        viewAvailableDetectives();
        System.out.print("Enter Detective ID to assign: ");
        String did = scanner.nextLine();
        Detective d = findDetectiveById(did);
        
        if (d != null && d.isAvailable()) {
            if (c.getAssignedDetectiveId() != null) {
                Detective oldD = findDetectiveById(c.getAssignedDetectiveId());
                if (oldD != null) {
                    oldD.markAvailable();
                    dbManager.saveRecord(oldD);
                }
            }
            c.setAssignedDetectiveId(did);
            d.assignToCase(cid);
            dbManager.saveRecord(c);
            dbManager.saveRecord(d);
            System.out.println("Detective " + d.getName() + " assigned to case " + cid);
        } else {
            System.out.println("Detective not found or not available.");
        }
    }

    private void addSuspect() throws CaseNotFoundException, InvalidInputException {
        System.out.print("Enter Case ID to link suspect: ");
        String cid = scanner.nextLine();
        CrimeCase c = findCaseById(cid);
        if (c == null) throw new CaseNotFoundException(cid);
        
        String name = getValidatedInput("Suspect Name: ", "[a-zA-Z ]{2,}");
        int age = getValidatedInt("Suspect Age (1-100): ", 1, 100);
        String phone = getValidatedInput("Contact Number (10 digits): ", "\\d{10}");
        String motive = getValidatedInput("Motive: ", ".+");
        String alibi = getValidatedInput("Alibi: ", ".+");
        
        String sid = Suspect.generateSuspectId();
        Suspect s = new Suspect(sid, name, age, phone, cid, motive, alibi);
        suspects.add(s);
        c.addSuspect(sid);
        dbManager.saveRecord(s);
        dbManager.saveRecord(c);
        System.out.println("Suspect added: " + sid);
    }

    private void addEvidence() throws CaseNotFoundException, InvalidInputException {
        System.out.print("Enter Case ID to link evidence: ");
        String cid = scanner.nextLine();
        CrimeCase c = findCaseById(cid);
        if (c == null) throw new CaseNotFoundException(cid);

        // Authorization check: If logged in as detective, can only add evidence to assigned case
        if (loginManager.getCurrentRole().equalsIgnoreCase("Detective")) {
            String myId = loginManager.getCurrentUserId();
            if (c.getAssignedDetectiveId() == null || !c.getAssignedDetectiveId().equalsIgnoreCase(myId)) {
                System.out.println("ACCESS DENIED: You can only add evidence to cases assigned to you.");
                return;
            }
        }
        
        String type = getValidatedInput("Evidence Type (e.g. Weapon, Fingerprint): ", ".+");
        String desc = getValidatedInput("Description: ", ".+");
        String loc = getValidatedInput("Collection Location: ", ".+");
        String date = getValidatedInput("Collection Date (YYYY-MM-DD): ", "\\d{4}-\\d{2}-\\d{2}");
        
        String eid = Evidence.generateEvidenceId();
        Evidence ev = new Evidence(eid, cid, type, desc, loginManager.getCurrentUser(), date, loc);
        evidenceList.add(ev);
        c.addEvidence(eid);
        dbManager.saveEvidence(evidenceList);
        dbManager.saveRecord(c);
        System.out.println("Evidence logged: " + eid);
    }

    private void viewEvidenceByCase() throws CaseNotFoundException {
        System.out.print("Enter Case ID: ");
        String cid = scanner.nextLine();
        if (findCaseById(cid) == null) throw new CaseNotFoundException(cid);
        
        printHeader("EVIDENCE FOR CASE " + cid);
        boolean found = false;
        for (Evidence ev : evidenceList) {
            if (ev.getCaseId().equals(cid)) {
                System.out.println(ev);
                found = true;
            }
        }
        if (!found) System.out.println("No evidence found for this case.");
    }

    private void addDetective() throws InvalidInputException {
        String name = getValidatedInput("Detective Name: ", "[a-zA-Z ]{2,}");
        int age = getValidatedInt("Age: ", 21, 65);
        String phone = getValidatedInput("Contact: ", "\\d{10}");
        String badge = getValidatedInput("Badge Number (DET-BADGE-X): ", "DET-BADGE-\\d+");
        String spec = getValidatedInput("Specialization: ", ".+");
        String user = getValidatedInput("New Username: ", ".+");
        String pass = getValidatedInput("New Password: ", ".{4,}");
        
        String did = Detective.generateDetectiveId();
        Detective d = new Detective(did, name, age, phone, badge, spec, user, pass);
        detectives.add(d);
        loginManager.addDetective(d);
        dbManager.saveRecord(d);
        System.out.println("Detective registered: " + did);
    }

    private void viewAllDetectives() {
        printHeader("REGISTERED DETECTIVES");
        for (Detective d : detectives) {
            System.out.println(d);
        }
    }

    private void viewDetectiveWorkload() {
        printHeader("DETECTIVE WORKLOAD");
        for (Detective d : detectives) {
            int count = 0;
            for (CrimeCase c : cases) {
                if (d.getId().equals(c.getAssignedDetectiveId())) count++;
            }
            System.out.println(d.getName() + " (" + d.getId() + ") | Active Cases: " + count);
        }
    }

    private void viewFilteredCases(String status) {
        printHeader(status.toUpperCase() + " CASES");
        for (CrimeCase c : cases) {
            if (c.getStatus().equalsIgnoreCase(status)) {
                System.out.println(c);
            }
        }
    }

    private void viewFullCaseReport() throws CaseNotFoundException {
        System.out.print("Enter Case ID: ");
        String cid = scanner.nextLine();
        CrimeCase c = findCaseById(cid);
        if (c == null) throw new CaseNotFoundException(cid);
        
        System.out.println(c);
        System.out.println("\n--- SUSPECTS ---");
        for (Suspect s : suspects) {
            if (s.getCaseId().equals(cid)) System.out.println(s);
        }
        System.out.println("\n--- EVIDENCE ---");
        for (Evidence e : evidenceList) {
            if (e.getCaseId().equals(cid)) System.out.println(e);
        }
    }

    // --- Detective Specific Logic ---

    private void viewMyCases() {
        printHeader("MY ASSIGNED CASES");
        boolean found = false;
        String myId = loginManager.getCurrentUserId(); 
        for (CrimeCase c : cases) {
            if (myId.equals(c.getAssignedDetectiveId())) {
                System.out.println(c);
                found = true;
            }
        }
        if (!found) System.out.println("You have no cases assigned.");
    }

    private void searchSuspectByName() {
        System.out.print("Enter Suspect Name: ");
        String name = scanner.nextLine().toLowerCase();
        for (Suspect s : suspects) {
            if (s.getName().toLowerCase().contains(name)) {
                System.out.println(s);
            }
        }
    }

    private void updateSuspectStatus() throws InvalidInputException {
        System.out.print("Enter Suspect ID: ");
        String sid = scanner.nextLine();
        for (Suspect s : suspects) {
            if (s.getId().equals(sid)) {
                System.out.println("New Status: [1] Under Investigation [2] Cleared [3] Arrested");
                int opt = getValidatedInt("Choice: ", 1, 3);
                String[] states = {"Under Investigation", "Cleared", "Arrested"};
                s.setStatus(states[opt-1]);
                dbManager.saveRecord(s);
                System.out.println("Suspect status updated.");
                return;
            }
        }
        System.out.println("Suspect not found.");
    }

    // --- Utility Methods ---

    private CrimeCase findCaseById(String id) {
        for (CrimeCase c : cases) if (c.getCaseId().equalsIgnoreCase(id)) return c;
        return null;
    }

    private Detective findDetectiveById(String id) {
        for (Detective d : detectives) if (d.getId().equalsIgnoreCase(id)) return d;
        return null;
    }

    private void viewAvailableDetectives() {
        System.out.println("Available Detectives:");
        for (Detective d : detectives) {
            if (d.isAvailable()) System.out.println(d.getId() + " | " + d.getName());
        }
    }

    private void printHeader(String title) {
        System.out.println("\n╔" + "═".repeat(50) + "╗");
        System.out.println("║ " + String.format("%-48s", title) + " ║");
        System.out.println("╚" + "═".repeat(50) + "╝");
    }

    private void printDivider() {
        System.out.println("-".repeat(52));
    }

    private void pressEnterToContinue() {
        System.out.print("\nPress ENTER to continue...");
        scanner.nextLine();
    }

    private String getValidatedInput(String prompt, String regex) throws InvalidInputException {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine();
            try {
                if (!input.matches(regex)) {
                    throw new InvalidInputException("Format does not match required pattern.");
                }
                return input;
            } catch (InvalidInputException e) {
                System.out.println(e.getMessage() + " Please try again.");
            }
        }
    }

    private int getValidatedInt(String prompt, int min, int max) throws InvalidInputException {
        while (true) {
            System.out.print(prompt);
            try {
                String input = scanner.nextLine();
                int val;
                try {
                    val = Integer.parseInt(input);
                } catch (NumberFormatException e) {
                    throw new InvalidInputException("Must be a valid integer.");
                }
                if (val < min || val > max) {
                    throw new InvalidInputException("Must be between " + min + " and " + max + ".");
                }
                return val;
            } catch (InvalidInputException e) {
                System.out.println(e.getMessage() + " Please try again.");
            }
        }
    }
}
