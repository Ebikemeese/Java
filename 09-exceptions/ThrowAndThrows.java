/**
 * W3Schools Java Tutorial: Java The throw and throws Keywords
 * The 'throw' keyword is used to throw an exception explicitly.
 * The 'throws' keyword is used to declare an exception in the method signature (checked exceptions).
 */

import java.io.IOException;

public class ThrowAndThrows {

    // Method using 'throw' keyword for custom logic validation
    static void checkAge(int age) {
        if (age < 18) {
            // Throw an ArithmeticException / IllegalArgumentException
            throw new ArithmeticException("Access denied - You must be at least 18 years old.");
        } else {
            System.out.println("Access granted - You are old enough!");
        }
    }

    // Method declaring 'throws' checked exception
    static void readFileSimulated(String fileName) throws IOException {
        if (fileName == null || fileName.isEmpty()) {
            throw new IOException("File name cannot be empty or null.");
        }
        System.out.println("Reading simulated file: " + fileName);
    }

    public static void main(String[] args) {
        // Handling the thrown unchecked exception
        try {
            checkAge(15); // Set age to 15 (which is below 18...)
        } catch (ArithmeticException e) {
            System.out.println("Caught thrown exception: " + e.getMessage());
        }

        // Calling valid age
        checkAge(20);

        // Handling method with 'throws'
        try {
            readFileSimulated("");
        } catch (IOException e) {
            System.out.println("Handled throws IOException: " + e.getMessage());
        }
    }
}
