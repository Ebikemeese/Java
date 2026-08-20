/**
 * W3Schools Java Tutorial: Java For Loops and Nested Loops
 */
public class ForLoops {
    public static void main(String[] args) {
        // 1. Standard For Loop
        // Syntax: for (statement 1; statement 2; statement 3) { code block }
        System.out.println("--- 1. Standard For Loop (0 to 4) ---");
        for (int i = 0; i < 5; i++) {
            System.out.println("i = " + i);
        }

        // Even numbers from 0 to 10
        System.out.println("\n--- Even numbers 0 to 10 ---");
        for (int i = 0; i <= 10; i += 2) {
            System.out.println(i);
        }

        // 2. Nested Loops (Loop inside a loop)
        System.out.println("\n--- 2. Nested Loops ---");
        // Outer loop
        for (int i = 1; i <= 2; i++) {
            System.out.println("Outer: " + i); // Executes 2 times

            // Inner loop
            for (int j = 1; j <= 3; j++) {
                System.out.println(" Inner: " + j); // Executes 6 times (2 * 3)
            }
        }

        // 3. Real-Life Example: Multiplication Table
        System.out.println("\n--- 3. Multiplication Table for 2 ---");
        int number = 2;
        for (int i = 1; i <= 5; i++) {
            System.out.println(number + " x " + i + " = " + (number * i));
        }

        // 4. For-Each Loop (Enhanced For Loop)
        // Used exclusively to loop through elements in an array or collection
        System.out.println("\n--- 4. For-Each Loop ---");
        String[] cars = {"Volvo", "BMW", "Ford", "Mazda"};
        for (String car : cars) {
            System.out.println("Car: " + car);
        }
    }
}
