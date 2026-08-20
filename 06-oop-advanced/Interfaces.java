/**
 * W3Schools Java Tutorial: Java Interfaces
 * An interface is a completely "abstract class" that is used to group related methods with empty bodies.
 * To access the interface methods, the interface must be "implemented" (like inherited) by another class with the 'implements' keyword.
 *
 * Why Interfaces?
 * 1. To achieve total abstraction.
 * 2. To support multiple inheritance (a class can implement multiple interfaces).
 */

// First Interface
interface FirstInterface {
    public void myMethod(); // interface method
}

// Second Interface
interface SecondInterface {
    public void myOtherMethod(); // interface method
}

// Animal Interface with a constant and a default method
interface AnimalInterface {
    // Interface attributes are by default public, static, and final
    int LEGS = 4;

    void animalSound(); // Abstract method
    void sleep();        // Abstract method

    // Default method (Java 8+)
    default void run() {
        System.out.println("Animal runs fast!");
    }
}

// DemoClass implements multiple interfaces
class DemoClass implements FirstInterface, SecondInterface {
    @Override
    public void myMethod() {
        System.out.println("Implementation of FirstInterface method.");
    }

    @Override
    public void myOtherMethod() {
        System.out.println("Implementation of SecondInterface method.");
    }
}

// Dog implementation of AnimalInterface
class InterfaceDog implements AnimalInterface {
    @Override
    public void animalSound() {
        System.out.println("The dog says: woof woof");
    }

    @Override
    public void sleep() {
        System.out.println("Zzz...");
    }
}

public class Interfaces {
    public static void main(String[] args) {
        DemoClass demo = new DemoClass();
        demo.myMethod();
        demo.myOtherMethod();

        System.out.println("\n--- Interface Dog ---");
        InterfaceDog myDog = new InterfaceDog();
        myDog.animalSound();
        myDog.sleep();
        myDog.run(); // Calls default method
        System.out.println("Number of legs constant: " + AnimalInterface.LEGS);
    }
}
