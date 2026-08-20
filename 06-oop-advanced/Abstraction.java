/**
 * W3Schools Java Tutorial: Java Abstraction
 * Data abstraction is the process of hiding certain details and showing only essential information to the user.
 * Abstraction can be achieved with either abstract classes or interfaces.
 *
 * An abstract class cannot be used to create objects (to access it, it must be inherited from another class).
 * An abstract method can only be used in an abstract class, and it does not have a body.
 */

// Abstract Class
abstract class Shape {
    String color;

    // Abstract class constructor
    public Shape(String color) {
        this.color = color;
    }

    // Abstract method (must be implemented by subclass)
    public abstract double calculateArea();

    // Regular concrete method
    public void displayColor() {
        System.out.println("Shape color: " + color);
    }
}

// Subclass (Child) implementing abstract methods
class Circle extends Shape {
    double radius;

    public Circle(String color, double radius) {
        super(color);
        this.radius = radius;
    }

    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }
}

class Rectangle extends Shape {
    double length;
    double width;

    public Rectangle(String color, double length, double width) {
        super(color);
        this.length = length;
        this.width = width;
    }

    @Override
    public double calculateArea() {
        return length * width;
    }
}

public class Abstraction {
    public static void main(String[] args) {
        // Shape s = new Shape("Red"); // Error: Shape is abstract; cannot be instantiated

        Circle circle = new Circle("Red", 5.0);
        circle.displayColor();
        System.out.println("Circle Area: " + circle.calculateArea());

        Rectangle rectangle = new Rectangle("Blue", 4.0, 6.0);
        rectangle.displayColor();
        System.out.println("Rectangle Area: " + rectangle.calculateArea());
    }
}
