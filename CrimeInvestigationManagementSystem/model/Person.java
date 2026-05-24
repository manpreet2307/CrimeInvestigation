package model;

// File: model/Person.java

/**
 * Person.java
 * Abstract base class for all human entities in the system.
 * Implements encapsulation and abstraction.
 * 
 * @author CIMS Development Team
 * @version 1.0
 */
public abstract class Person {
    private String id;
    private String name;
    private int age;
    private String contactNumber;

    // Default constructor
    public Person() {
    }

    // Parameterized constructor
    public Person(String id, String name, int age, String contactNumber) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.contactNumber = contactNumber;
    }

    // Abstract method to be implemented by subclasses
    public abstract String getRole();

    // Concrete method to get formatted details
    public String getDetails() {
        return String.format("ID: %s | Name: %s | Age: %d | Contact: %s", id, name, age, contactNumber);
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getContactNumber() { return contactNumber; }
    public void setContactNumber(String contactNumber) { this.contactNumber = contactNumber; }

    @Override
    public String toString() {
        return getDetails() + " | Role: " + getRole();
    }
}
