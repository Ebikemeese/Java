/**
 * W3Schools Java Tutorial: Java Constructors
 * A constructor in Java is a special method that is used to initialize objects.
 * The constructor is called when an object of a class is created.
 */
public class Constructors {
    int modelYear;
    String modelName;

    // 1. Default / No-argument Constructor
    public Constructors() {
        modelYear = 2020;
        modelName = "Generic Model";
    }

    // 2. Parameterized Constructor (Constructor Overloading)
    public Constructors(int year, String name) {
        this.modelYear = year;
        this.modelName = name;
    }

    public static void main(String[] args) {
        // Calling default constructor
        Constructors car1 = new Constructors();
        System.out.println("Car 1: " + car1.modelYear + " " + car1.modelName);

        // Calling parameterized constructor
        Constructors car2 = new Constructors(1969, "Mustang");
        System.out.println("Car 2: " + car2.modelYear + " " + car2.modelName);

        Constructors car3 = new Constructors(2024, "Corvette");
        System.out.println("Car 3: " + car3.modelYear + " " + car3.modelName);
    }
}
