/**
 * W3Schools Java Tutorial: Java Recursion
 * Recursion is the technique of making a function call itself.
 * This technique provides a way to break complicated problems down into simple problems which are easier to solve.
 */
public class Recursion {

    // Example 1: Sum of a range of numbers from 1 to k
    // 10 + sum(9) + sum(8) + ... + sum(1) + 0
    public static int sum(int k) {
        if (k > 0) {
            return k + sum(k - 1);
        } else {
            return 0; // Halting condition (base case)
        }
    }

    // Example 2: Sum numbers between a start and end range
    public static int sumRange(int start, int end) {
        if (end > start) {
            return end + sumRange(start, end - 1);
        } else {
            return end; // Base case
        }
    }

    // Example 3: Factorial of a number (n! = n * (n-1)!)
    public static long factorial(int n) {
        if (n <= 1) {
            return 1; // Base case
        }
        return n * factorial(n - 1);
    }

    // Example 4: Fibonacci sequence (0, 1, 1, 2, 3, 5, 8, ...)
    public static int fibonacci(int n) {
        if (n <= 0) return 0;
        if (n == 1) return 1;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void main(String[] args) {
        int sumResult = sum(10);
        System.out.println("Sum from 1 to 10: " + sumResult); // 55

        int rangeResult = sumRange(5, 10);
        System.out.println("Sum between 5 and 10: " + rangeResult); // 45

        long fact5 = factorial(5);
        System.out.println("Factorial of 5 (5!): " + fact5); // 120

        System.out.print("First 7 Fibonacci numbers: ");
        for (int i = 0; i < 7; i++) {
            System.out.print(fibonacci(i) + " ");
        }
        System.out.println();
    }
}
