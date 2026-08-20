/**
 * W3Schools Java Tutorial: Java Modifiers
 * Java divides modifiers into two groups:
 * 1. Access Modifiers - controls the access level (public, default/package-private, private, protected)
 * 2. Non-Access Modifiers - do not control access level, but provide other functionality (final, static, abstract, etc.)
 */

// Abstract class (Non-access modifier)
abstract class MainTemplate {
    public String fname = "John";
    public int age = 24;
    public abstract void study(); // abstract method has no body
}

// Subclass inherits from MainTemplate
class Student extends MainTemplate {
    public int graduationYear = 2025;
    
    // Implementing the abstract method
    public void study() {
        System.out.println("Studying all day long for graduation in " + graduationYear);
    }
}

public class Modifiers {
    // Attributes with different modifiers
    public String publicField = "Accessible everywhere";
    private String privateField = "Accessible only within this class";
    final int finalField = 100; // Cannot be modified
    static int staticCounter = 0; // Shared among all instances

    public Modifiers() {
        staticCounter++;
    }

    public static void main(String[] args) {
        // Accessing static modifier
        System.out.println("Initial staticCounter: " + staticCounter);
        Modifiers obj1 = new Modifiers();
        Modifiers obj2 = new Modifiers();
        System.out.println("staticCounter after 2 instances: " + staticCounter);

        // Accessing instance fields
        System.out.println("Public field: " + obj1.publicField);
        System.out.println("Private field: " + obj1.privateField);
        System.out.println("Final field: " + obj1.finalField);

        // Using abstract class and subclass
        Student student = new Student();
        System.out.println("Student name: " + student.fname + ", Age: " + student.age);
        student.study();
    }
}
