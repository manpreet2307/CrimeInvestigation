package auth;

import model.Person;

// File: auth/Admin.java

/**
 * Admin.java
 * Represents a system administrator with full access.
 * 
 * @author CIMS Development Team
 * @version 1.0
 */
public class Admin extends Person {
    private String adminCode;
    private String username;
    private String password;

    // Default constructor
    public Admin() {
        super();
    }

    // Parameterized constructor
    public Admin(String id, String name, int age, String contactNumber, 
                 String adminCode, String username, String password) {
        super(id, name, age, contactNumber);
        this.adminCode = adminCode;
        this.username = username;
        this.password = password;
    }

    @Override
    public String getRole() {
        return "Admin";
    }

    public boolean validateCredentials(String username, String password) {
        return this.username.equals(username) && this.password.equals(password);
    }

    // Getters and Setters
    public String getAdminCode() { return adminCode; }
    public void setAdminCode(String adminCode) { this.adminCode = adminCode; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    @Override
    public String toString() {
        return String.format("%s | Admin Code: %s | Username: %s", 
            super.toString(), adminCode, username);
    }
}
