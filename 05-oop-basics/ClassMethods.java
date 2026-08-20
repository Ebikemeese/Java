/**
 * W3Schools Java Tutorial: Java Class Methods
 * Static vs Public / Instance methods
 */
public class ClassMethods {

    // 1. Static method - can be accessed without creating an object of the class
    static void myStaticMethod() {
        System.out.println("Static methods can be called without creating objects");
    }

    // 2. Public / Instance method - can only be accessed by creating an object
    public void myPublicMethod() {
        System.out.println("Public methods must be called by creating objects");
    }

    // 3. Method that accesses object attributes
    int maxSpeed;
    public void fullThrottle() {
        System.out.println("The car is going as fast as it can! Max speed: " + maxSpeed + " mph");
    }

    public void speed(int currentSpeed) {
        System.out.println("Current speed: " + currentSpeed + " mph");
    }

    public static void main(String[] args) {
        // Call static method directly
        myStaticMethod();

        // Call public method through an object
        ClassMethods myObj = new ClassMethods();
        myObj.myPublicMethod();

        // Call methods with attributes and parameters
        myObj.maxSpeed = 200;
        myObj.fullThrottle();
        myObj.speed(85);
    }
}
