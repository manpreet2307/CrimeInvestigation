package database;

import model.*;
import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;

// File: database/DatabaseManager.java

/**
 * DatabaseManager.java
 * Handles file-based data persistence for the CIMS application.
 * Uses pipe (|) as a delimiter for text files.
 * 
 * @author CIMS Development Team
 * @version 1.0
 */
public class DatabaseManager {
    private static final String DATA_DIR = "CrimeInvestigationManagementSystem/data/";
    private static final String CASES_FILE = DATA_DIR + "cases.txt";
    private static final String SUSPECTS_FILE = DATA_DIR + "suspects.txt";
    private static final String DETECTIVES_FILE = DATA_DIR + "detectives.txt";
    private static final String EVIDENCE_FILE = DATA_DIR + "evidence.txt";

    public DatabaseManager() {
        ensureDataDirectoryExists();
    }

    private void ensureDataDirectoryExists() {
        File directory = new File(DATA_DIR);
        if (!directory.exists()) {
            directory.mkdirs();
        }
    }

    // --- Save Methods (Polymorphism / Overloading) ---

    public void saveRecord(CrimeCase c) {
        ArrayList<CrimeCase> cases = loadCases();
        boolean found = false;
        for (int i = 0; i < cases.size(); i++) {
            if (cases.get(i).getCaseId().equals(c.getCaseId())) {
                cases.set(i, c);
                found = true;
                break;
            }
        }
        if (!found) cases.add(c);
        saveCases(cases);
    }

    public void saveRecord(Suspect s) {
        ArrayList<Suspect> suspects = loadSuspects();
        boolean found = false;
        for (int i = 0; i < suspects.size(); i++) {
            if (suspects.get(i).getId().equals(s.getId())) {
                suspects.set(i, s);
                found = true;
                break;
            }
        }
        if (!found) suspects.add(s);
        saveSuspects(suspects);
    }

    public void saveRecord(Detective d) {
        ArrayList<Detective> detectives = loadDetectives();
        boolean found = false;
        for (int i = 0; i < detectives.size(); i++) {
            if (detectives.get(i).getId().equals(d.getId())) {
                detectives.set(i, d);
                found = true;
                break;
            }
        }
        if (!found) detectives.add(d);
        saveDetectives(detectives);
    }

    // --- Bulk Save Methods ---

    public void saveCases(ArrayList<CrimeCase> cases) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(CASES_FILE))) {
            for (CrimeCase c : cases) {
                String suspectIds = String.join(",", c.getSuspectIds());
                String evidenceIds = String.join(",", c.getEvidenceIds());
                bw.write(String.format("%s|%s|%s|%s|%s|%s|%s|%s|%s\n",
                    c.getCaseId(), c.getTitle(), c.getDescription(), c.getLocation(), c.getDateReported(),
                    c.getStatus(), c.getAssignedDetectiveId(), suspectIds, evidenceIds));
            }
        } catch (IOException e) {
            System.err.println("Error saving cases: " + e.getMessage());
        }
    }

    public void saveSuspects(ArrayList<Suspect> suspects) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(SUSPECTS_FILE))) {
            for (Suspect s : suspects) {
                bw.write(String.format("%s|%s|%s|%d|%s|%s|%s|%s\n",
                    s.getId(), s.getCaseId(), s.getName(), s.getAge(),
                    s.getContactNumber(), s.getMotive(), s.getAlibi(), s.getStatus()));
            }
        } catch (IOException e) {
            System.err.println("Error saving suspects: " + e.getMessage());
        }
    }

    public void saveDetectives(ArrayList<Detective> detectives) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(DETECTIVES_FILE))) {
            for (Detective d : detectives) {
                bw.write(String.format("%s|%s|%d|%s|%s|%s|%s|%b|%s|%s\n",
                    d.getId(), d.getName(), d.getAge(), d.getContactNumber(),
                    d.getBadgeNumber(), d.getSpecialization(), d.getAssignedCaseId(), 
                    d.isAvailable(), d.getUsername(), d.getPassword()));
            }
        } catch (IOException e) {
            System.err.println("Error saving detectives: " + e.getMessage());
        }
    }

    public void saveEvidence(ArrayList<Evidence> evidenceList) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(EVIDENCE_FILE))) {
            for (Evidence ev : evidenceList) {
                bw.write(String.format("%s|%s|%s|%s|%s|%s|%s\n",
                    ev.getEvidenceId(), ev.getCaseId(), ev.getType(), ev.getDescription(),
                    ev.getCollectedBy(), ev.getDateCollected(), ev.getLocation()));
            }
        } catch (IOException e) {
            System.err.println("Error saving evidence: " + e.getMessage());
        }
    }

    // --- Load Methods ---

    public ArrayList<CrimeCase> loadCases() {
        ArrayList<CrimeCase> cases = new ArrayList<>();
        File file = new File(CASES_FILE);
        if (!file.exists()) return cases;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                CrimeCase c = parseCase(line);
                if (c != null) {
                    cases.add(c);
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading cases: " + e.getMessage());
        }
        return cases;
    }

    public ArrayList<Suspect> loadSuspects() {
        ArrayList<Suspect> suspects = new ArrayList<>();
        File file = new File(SUSPECTS_FILE);
        if (!file.exists()) return suspects;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                Suspect s = parseSuspect(line);
                if (s != null) {
                    suspects.add(s);
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading suspects: " + e.getMessage());
        }
        return suspects;
    }

    public ArrayList<Detective> loadDetectives() {
        ArrayList<Detective> detectives = new ArrayList<>();
        File file = new File(DETECTIVES_FILE);
        if (!file.exists()) return detectives;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                Detective d = parseDetective(line);
                if (d != null) {
                    detectives.add(d);
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading detectives: " + e.getMessage());
        }
        return detectives;
    }

    public ArrayList<Evidence> loadEvidence() {
        ArrayList<Evidence> evidenceList = new ArrayList<>();
        File file = new File(EVIDENCE_FILE);
        if (!file.exists()) return evidenceList;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                Evidence ev = parseEvidence(line);
                if (ev != null) {
                    evidenceList.add(ev);
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading evidence: " + e.getMessage());
        }
        return evidenceList;
    }

    // --- Parsing Methods ---

    private CrimeCase parseCase(String line) {
        String[] parts = line.split("\\|");
        if (parts.length < 7) return null;
        CrimeCase c = new CrimeCase(parts[0], parts[1], parts[2], parts[3], parts[4]);
        c.setStatus(parts[5]);
        c.setAssignedDetectiveId(parts[6].equals("null") ? null : parts[6]);
        if (parts.length > 7 && !parts[7].isEmpty()) {
            c.setSuspectIds(new ArrayList<>(Arrays.asList(parts[7].split(","))));
        }
        if (parts.length > 8 && !parts[8].isEmpty()) {
            c.setEvidenceIds(new ArrayList<>(Arrays.asList(parts[8].split(","))));
        }
        return c;
    }

    private Suspect parseSuspect(String line) {
        String[] parts = line.split("\\|");
        if (parts.length < 8) return null;
        try {
            Suspect s = new Suspect(parts[0], parts[2], Integer.parseInt(parts[3]), parts[4], parts[1], parts[5], parts[6]);
            s.setStatus(parts[7]);
            return s;
        } catch (NumberFormatException e) {
            System.err.println("Malformed age in suspect record: " + line);
            return null;
        }
    }

    private Detective parseDetective(String line) {
        String[] parts = line.split("\\|");
        if (parts.length < 10) return null;
        try {
            Detective d = new Detective(parts[0], parts[1], Integer.parseInt(parts[2]), parts[3], parts[4], parts[5], parts[8], parts[9]);
            d.setAssignedCaseId(parts[6].equals("null") ? null : parts[6]);
            d.setAvailable(Boolean.parseBoolean(parts[7]));
            return d;
        } catch (NumberFormatException e) {
            System.err.println("Malformed age in detective record: " + line);
            return null;
        }
    }

    private Evidence parseEvidence(String line) {
        String[] parts = line.split("\\|");
        if (parts.length < 7) return null;
        return new Evidence(parts[0], parts[1], parts[2], parts[3], parts[4], parts[5], parts[6]);
    }
}
