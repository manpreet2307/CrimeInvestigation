package auth;

import model.Detective;
import model.Person;
import java.util.ArrayList;

// File: auth/LoginManager.java

/**
 * LoginManager.java
 * Handles authentication and session management.
 * 
 * @author CIMS Development Team
 * @version 1.0
 */
public class LoginManager {
    private ArrayList<Person> users;
    private String currentUser;
    private String currentUserId;
    private String currentRole;

    public LoginManager() {
        this.users = new ArrayList<>();
        loadDefaultCredentials();
    }

    private void loadDefaultCredentials() {
        // Default Admin
        users.add(new Admin("ADM-001", "System Administrator", 40, "0000000000", "ADMIN-CODE-1", "admin", "admin123"));
        
        // Default Detective
        users.add(new Detective("DET-001", "James Carter", 38, "9123456789", "DET-BADGE-77", "Forensics", "detective1", "det123"));
    }

    public boolean login(String username, String password, String role) {
        for (Person p : users) {
            if (role.equalsIgnoreCase("Admin") && p instanceof Admin) {
                Admin a = (Admin) p;
                if (a.getUsername().equals(username) && a.getPassword().equals(password)) {
                    this.currentUser = a.getName();
                    this.currentUserId = a.getId();
                    this.currentRole = "Admin";
                    return true;
                }
            } else if (role.equalsIgnoreCase("Detective") && p instanceof Detective) {
                Detective d = (Detective) p;
                if (d.getUsername().equals(username) && d.getPassword().equals(password)) {
                    this.currentUser = d.getName();
                    this.currentUserId = d.getId();
                    this.currentRole = "Detective";
                    return true;
                }
            }
        }
        return false;
    }

    public void logout() {
        this.currentUser = null;
        this.currentRole = null;
        this.currentUserId = null;
    }

    public boolean isLoggedIn() {
        return currentUser != null;
    }

    public String getCurrentUser() {
        return currentUser;
    }

    public String getCurrentUserId() {
        return currentUserId;
    }

    public String getCurrentRole() {
        return currentRole;
    }

    public void addUser(Person p) {
        users.add(p);
    }

    public ArrayList<Detective> getDetectives() {
        ArrayList<Detective> dets = new ArrayList<>();
        for (Person p : users) {
            if (p instanceof Detective) dets.add((Detective) p);
        }
        return dets;
    }

    public void addDetective(Detective d) {
        users.add(d);
    }
}
