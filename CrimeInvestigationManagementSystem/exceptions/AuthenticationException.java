package exceptions;

// File: exceptions/AuthenticationException.java

/**
 * Custom exception thrown when login credentials are incorrect.
 * 
 * @author CIMS Development Team
 * @version 1.0
 */
public class AuthenticationException extends Exception {
    public AuthenticationException() {
        super("ACCESS DENIED: Invalid username or password.");
    }
}
