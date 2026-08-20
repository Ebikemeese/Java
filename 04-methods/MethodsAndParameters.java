/**
 * W3Schools Java Tutorial: Java Methods and Parameters
 * A method is a block of code which only runs when it is called.
 */
public class MethodsAndParameters {

    // 1. A simple method
    static void myMethod() {
        System.out.println("I just got executed!");
    }

    // 2. Method with single parameter
    static void greet(String fname) {
        System.out.println("Hello, " + fname + " Refsnes");
    }

    // 3. Method with multiple parameters
    static void printPersonInfo(String fname, int age) {
        System.out.println(fname + " is " + age + " years old.");
    }

    // 4. Method with return value (int)
    static int add(int x, int y) {
        return x + y;
    }

    // 5. Method with conditional logic (if...else)
    static void checkAge(int age) {
        if (age < 18) {
            System.out.println("Access denied - You are not old enough!");
        } else {
            System.out.println("Access granted - You are old enough!");
        }
    }

    public static void main(String[] args) {
        // Calling basic method
        myMethod();
        myMethod();

        // Calling method with parameters
        System.out.println("\n--- Parameters Demo ---");
        greet("Liam");
        greet("Jenny");
        greet("Anja");

        // Calling method with multiple parameters
        System.out.println("\n--- Multiple Parameters ---");
        printPersonInfo("Liam", 5);
        printPersonInfo("Jenny", 8);
        printPersonInfo("Anja", 31);

        // Calling method with return values
        System.out.println("\n--- Return Values ---");
        int sumResult = add(5, 3);
        System.out.println("5 + 3 = " + sumResult);
        System.out.println("10 + 20 = " + add(10, 20));

        // Calling method with if...else
        System.out.println("\n--- Method with Conditionals ---");
        checkAge(20);
        checkAge(15);
    }
}
