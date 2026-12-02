//package com.epam.campus;

 /**
 * Main application class to test the Person class.
 */
public class App1 {
    public static void main(String[] args) {
        // Creating a Person object with valid name, age, and null address (will trigger validation error)
        Person p = new Person("Komal", 22, null);
        p.display();
    }
}

 /**
 * Represents a Person with encapsulated name, age, and address attributes.
 */
class Person {

    private String name;
    private int age;
    private String address;

    // Constructor to initialize Person fields using setter methods for validation
    Person(String name, int age, String address) {
        setName(name);
        setAge(age);
        setAddress(address);
    }

    public String getName() {
        return name;
    }

    // Sets the name with validation to ensure it's neither null nor empty
    public void setName(String name) {
        try {
            if (name == null || name.trim().isEmpty()) {
                throw new IllegalArgumentException("Name cannot be null or empty");
            }
            // Assignment happens here ONLY if validation passes successfully
            this.name = name;
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public int getAge() {
        return age;
    }

    // Sets the age with validation ensuring it is greater than zero
    public void setAge(int age) {
        if (age <= 0) {
            System.out.println("Error: Age cannot be negative or zero");
            return; // Exit method if validation fails
        }
        this.age = age; // Assign age if valid
    }

    public String getAddress() {
        return address;
    }

    // Sets the address with validation ensuring it is neither null nor empty
    public void setAddress(String address) {
        try {
            if (address == null || address.trim().isEmpty()) {
                throw new NullPointerException("Address cannot be null or empty");
            }
            // Assignment happens here ONLY if validation passes successfully
            this.address = address;
        } catch (NullPointerException | IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Displays the person's details in the console
    public void display() {
        System.out.println("Name : " + name + "; Age : " + age + "; Address : " + address);
    }
}