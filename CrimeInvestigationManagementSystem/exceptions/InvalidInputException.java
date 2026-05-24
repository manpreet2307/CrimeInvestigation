package exceptions;

// File: exceptions/InvalidInputException.java

/**
 * Custom exception thrown when user input fails validation rules.
 * 
 * @author CIMS Development Team
 * @version 1.0
 */
public class InvalidInputException extends Exception {
    public InvalidInputException(String message) {
        super("INVALID INPUT: " + message);
    }
}
