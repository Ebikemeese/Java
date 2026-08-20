/**
 * W3Schools Java Tutorial: Java User Input (Scanner)
 * The Scanner class is used to get user input, and it is found in the java.util package.
 */

import java.util.Scanner;

public class ScannerUserInput {
    public static void main(String[] args) {
        // Example showing simulated input / interactive scanner methods
        String sampleData = "John\n25\n75.5\ntrue\n";
        Scanner myObj = new Scanner(sampleData);

        System.out.println("Enter name, age, salary and status:");

        // String input (nextLine)
        String name = myObj.nextLine();

        // Numerical input (nextInt)
        int age = myObj.nextInt();

        // Double input (nextDouble)
        double salary = myObj.nextDouble();

        // Boolean input (nextBoolean)
        boolean isEmployed = myObj.nextBoolean();

        // Output input by user
        System.out.println("\n--- User Input Results ---");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Salary: $" + salary);
        System.out.println("Employed: " + isEmployed);

        myObj.close();

        /*
         * Common Scanner Methods in java.util.Scanner:
         * - nextBoolean(): Reads a boolean value from the user
         * - nextByte(): Reads a byte value from the user
         * - nextDouble(): Reads a double value from the user
         * - nextFloat(): Reads a float value from the user
         * - nextInt(): Reads a int value from the user
         * - nextLine(): Reads a String value from the user
         * - nextLong(): Reads a long value from the user
         * - nextShort(): Reads a short value from the user
         */
    }
}
