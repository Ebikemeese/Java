/**
 * W3Schools Java Tutorial: Java Classes and Objects
 * Java is an object-oriented programming language.
 * Everything in Java is associated with classes and objects, along with its attributes and methods.
 */

// A Class is like an object constructor, or a "blueprint" for creating objects.
class Car {
    String brand = "Ford";
    int modelYear = 1969;
}

public class ClassesAndObjects {
    int x = 5;

    public static void main(String[] args) {
        // 1. Create an Object of ClassesAndObjects
        ClassesAndObjects myObj1 = new ClassesAndObjects();
        System.out.println("myObj1.x = " + myObj1.x);

        // 2. Multiple Objects of the same class
        ClassesAndObjects myObj2 = new ClassesAndObjects();
        System.out.println("myObj2.x = " + myObj2.x);

        // 3. Using Multiple Classes (Car class defined above)
        Car myCar = new Car();
        System.out.println("Car Brand: " + myCar.brand + ", Year: " + myCar.modelYear);
    }
}
