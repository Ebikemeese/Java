/**
 * W3Schools Java Tutorial: Java Lambda Expressions
 * A lambda expression is a short block of code which takes in parameters and returns a value.
 * Lambda expressions are similar to methods, but they do not need a name and can be implemented right in the body of a method.
 *
 * Syntax:
 * (parameter1, parameter2) -> { code block }
 */

import java.util.ArrayList;
import java.util.function.Consumer;

// Functional Interface (Interface with a single abstract method)
@FunctionalInterface
interface StringFunction {
    String run(String str);
}

@FunctionalInterface
interface MathOperation {
    int operate(int a, int b);
}

public class LambdaExpressions {
    // Method that takes a lambda expression as a parameter
    public static void printFormatted(String str, StringFunction format) {
        String result = format.run(str);
        System.out.println(result);
    }

    public static void main(String[] args) {
        // 1. Using Lambda Expressions in an ArrayList forEach()
        ArrayList<Integer> numbers = new ArrayList<Integer>();
        numbers.add(5);
        numbers.add(9);
        numbers.add(8);
        numbers.add(1);

        System.out.println("--- ArrayList forEach with Lambda ---");
        numbers.forEach((n) -> { System.out.println(n); });

        // 2. Using Java's built-in Consumer interface to store a lambda in a variable
        System.out.println("\n--- Storing Lambda in Consumer ---");
        Consumer<Integer> method = (n) -> { System.out.println("Consumer item: " + n); };
        numbers.forEach(method);

        // 3. Custom Functional Interface with Lambda
        System.out.println("\n--- Custom Functional Interface ---");
        StringFunction exclaim = (s) -> s + "!";
        StringFunction ask = (s) -> s + "?";

        printFormatted("Hello", exclaim);
        printFormatted("Hello", ask);

        // 4. Lambda with Multiple Parameters
        MathOperation addition = (a, b) -> a + b;
        MathOperation multiplication = (a, b) -> a * b;

        System.out.println("Lambda Addition (10 + 5): " + addition.operate(10, 5));
        System.out.println("Lambda Multiplication (10 * 5): " + multiplication.operate(10, 5));
    }
}
