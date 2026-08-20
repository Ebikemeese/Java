/**
 * W3Schools Java Tutorial: Java Enums
 * An enum is a special "class" that represents a group of constants (unchangeable variables, like final variables).
 * To create an enum, use the 'enum' keyword (instead of class or interface).
 */

// Standalone Enum
enum Level {
    LOW,
    MEDIUM,
    HIGH
}

// Enum with Fields and Constructor
enum Planet {
    MERCURY(3.303e+23, 2.4397e6),
    VENUS(4.869e+24, 6.0518e6),
    EARTH(5.976e+24, 6.37814e6);

    private final double mass;   // in kilograms
    private final double radius; // in meters

    Planet(double mass, double radius) {
        this.mass = mass;
        this.radius = radius;
    }

    public double getMass() {
        return mass;
    }

    public double getRadius() {
        return radius;
    }
}

public class Enums {
    public static void main(String[] args) {
        // 1. Basic Enum Usage
        Level myVar = Level.MEDIUM;
        System.out.println("Enum value: " + myVar);

        // 2. Enum in a Switch Statement
        System.out.println("\n--- Enum in Switch ---");
        switch (myVar) {
            case LOW:
                System.out.println("Low level");
                break;
            case MEDIUM:
                System.out.println("Medium level");
                break;
            case HIGH:
                System.out.println("High level");
                break;
        }

        // 3. Loop Through an Enum using values()
        System.out.println("\n--- Loop through all Enum values ---");
        for (Level level : Level.values()) {
            System.out.println("Level: " + level);
        }

        // 4. Advanced Enum with properties
        System.out.println("\n--- Enum with Properties ---");
        for (Planet p : Planet.values()) {
            System.out.println("Planet: " + p + " | Mass: " + p.getMass() + " kg | Radius: " + p.getRadius() + " m");
        }
    }
}
