/**
 * W3Schools Java Tutorial: Java Inheritance (Subclass and Superclass)
 * In Java, it is possible to inherit attributes and methods from one class to another.
 * We group the "inheritance concept" into two categories:
 * - Subclass (child) - the class that inherits from another class
 * - Superclass (parent) - the class being inherited from
 * To inherit from a class, use the 'extends' keyword.
 */

// Superclass (Parent)
class Vehicle {
    protected String brand = "Ford"; // protected: accessible in subclass

    public void honk() {
        System.out.println("Tuut, tuut!");
    }
}

// Subclass (Child) inheriting from Vehicle
class InheritedCar extends Vehicle {
    private String modelName = "Mustang"; // Car attribute

    public void displayDetails() {
        // Accessing inherited brand and own modelName
        System.out.println("Brand: " + brand + ", Model: " + modelName);
    }
}

public class Inheritance {
    public static void main(String[] args) {
        // Create a myCar object
        InheritedCar myCar = new InheritedCar();

        // Call the honk() method (from the Vehicle superclass) on the myCar object
        myCar.honk();

        // Display attributes from both superclass and subclass
        myCar.displayDetails();
    }
}
