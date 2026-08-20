/**
 * W3Schools Java Tutorial: Java Scope
 * In Java, variables are only accessible inside the region they are created. This is called scope.
 */
public class Scope {

    // Class / Static scope variable
    static int classVar = 100;

    public static void main(String[] args) {
        // 1. Method Scope
        // Variables declared directly inside a method are available anywhere in the method following the line of code in which they were declared:
        int x = 10;
        System.out.println("Method scope x: " + x);
        System.out.println("Class scope classVar: " + classVar);

        // 2. Block Scope
        // A block of code refers to all of the code between curly braces { }.
        // Variables declared inside blocks of code are only accessible by the code between the curly braces, which follows the line in which the variable was declared:
        {
            int y = 20; // y only exists inside this block
            System.out.println("Inside block: x = " + x + ", y = " + y);
        }
        // System.out.println(y); // Error: cannot find symbol variable y

        // Loop block scope
        for (int i = 0; i < 3; i++) {
            System.out.println("Loop block scope i: " + i);
        }
        // System.out.println(i); // Error: i is not accessible outside the loop
    }
}
