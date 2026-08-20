/**
 * W3Schools Java Tutorial: Java Class Attributes (Fields)
 */
public class ClassAttributes {
    // 1. Class Attributes / Fields
    int x = 5;
    int y; // Uninitialized field (defaults to 0 for int)

    // 2. Final Attribute (cannot be overridden/modified)
    final double PI = 3.14;

    // Multiple attributes for a person
    String fname = "John";
    String lname = "Doe";
    int age = 24;

    public static void main(String[] args) {
        ClassAttributes myObj = new ClassAttributes();

        // Accessing attributes
        System.out.println("myObj.x: " + myObj.x);

        // Modifying attributes
        myObj.x = 40;
        myObj.y = 50;
        System.out.println("Modified myObj.x: " + myObj.x);
        System.out.println("Assigned myObj.y: " + myObj.y);

        // Multiple Objects maintain separate attribute states
        ClassAttributes myObj2 = new ClassAttributes();
        myObj2.x = 25;
        System.out.println("myObj.x (first object): " + myObj.x);   // 40
        System.out.println("myObj2.x (second object): " + myObj2.x); // 25

        // Accessing multiple attributes
        System.out.println("Name: " + myObj.fname + " " + myObj.lname);
        System.out.println("Age: " + myObj.age);
        System.out.println("Constant PI: " + myObj.PI);

        // myObj.PI = 3.15; // Error: cannot assign a value to a final variable
    }
}
