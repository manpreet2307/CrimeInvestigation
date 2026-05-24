package model;

// File: model/Manageable.java

/**
 * Manageable.java
 * Interface defining CRUD operations for system entities.
 * 
 * @author CIMS Development Team
 * @version 1.0
 */
public interface Manageable {
    void create();
    void update();
    void delete();
    void display();
}
