package exceptions;

// File: exceptions/CaseNotFoundException.java

/**
 * Custom exception thrown when a requested case ID does not exist in the system.
 * 
 * @author CIMS Development Team
 * @version 1.0
 */
public class CaseNotFoundException extends Exception {
    public CaseNotFoundException(String caseId) {
        super("ERROR: No case found with ID: " + caseId);
    }
}
