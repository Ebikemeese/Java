/**
 * W3Schools Java Tutorial: Java Operators
 * Operators are used to perform operations on variables and values.
 */
public class Operators {
    public static void main(String[] args) {
        int a = 10;
        int b = 3;

        // 1. Arithmetic Operators (+, -, *, /, %, ++, --)
        System.out.println("--- 1. Arithmetic Operators ---");
        System.out.println("a + b = " + (a + b)); // Addition: 13
        System.out.println("a - b = " + (a - b)); // Subtraction: 7
        System.out.println("a * b = " + (a * b)); // Multiplication: 30
        System.out.println("a / b = " + (a / b)); // Division (integer): 3
        System.out.println("a % b = " + (a % b)); // Modulus (remainder): 1

        int count = 5;
        System.out.println("Original count: " + count);
        System.out.println("Pre-increment (++count): " + (++count)); // 6
        System.out.println("Post-increment (count++): " + (count++)); // 6 (then becomes 7)
        System.out.println("Current count: " + count); // 7

        // 2. Assignment Operators (=, +=, -=, *=, /=, %=, &=, |=, ^=, >>=, <<=)
        System.out.println("\n--- 2. Assignment Operators ---");
        int x = 10;
        x += 5; // x = x + 5 (15)
        System.out.println("x += 5 -> " + x);
        x -= 3; // x = x - 3 (12)
        System.out.println("x -= 3 -> " + x);
        x *= 2; // x = x * 2 (24)
        System.out.println("x *= 2 -> " + x);
        x /= 4; // x = x / 4 (6)
        System.out.println("x /= 4 -> " + x);
        x %= 4; // x = x % 4 (2)
        System.out.println("x %= 4 -> " + x);

        // 3. Comparison (Relational) Operators (==, !=, >, <, >=, <=)
        System.out.println("\n--- 3. Comparison Operators ---");
        int num1 = 10, num2 = 20;
        System.out.println("num1 == num2: " + (num1 == num2)); // false
        System.out.println("num1 != num2: " + (num1 != num2)); // true
        System.out.println("num1 > num2: " + (num1 > num2));   // false
        System.out.println("num1 < num2: " + (num1 < num2));   // true
        System.out.println("num1 >= 10: " + (num1 >= 10));     // true
        System.out.println("num2 <= 20: " + (num2 <= 20));     // true

        // 4. Logical Operators (&&, ||, !)
        System.out.println("\n--- 4. Logical Operators ---");
        boolean condition1 = (num1 < 15); // true
        boolean condition2 = (num2 > 25); // false
        System.out.println("Logical AND (condition1 && condition2): " + (condition1 && condition2)); // false
        System.out.println("Logical OR (condition1 || condition2): " + (condition1 || condition2));   // true
        System.out.println("Logical NOT (!condition1): " + (!condition1));                             // false

        // 5. Bitwise Operators (&, |, ^, ~, <<, >>)
        System.out.println("\n--- 5. Bitwise Operators ---");
        int bit1 = 5;  // 0101 in binary
        int bit2 = 3;  // 0011 in binary
        System.out.println("5 & 3 (Bitwise AND): " + (bit1 & bit2)); // 0001 -> 1
        System.out.println("5 | 3 (Bitwise OR): " + (bit1 | bit2));  // 0111 -> 7
        System.out.println("5 ^ 3 (Bitwise XOR): " + (bit1 ^ bit2)); // 0110 -> 6
        System.out.println("~5 (Bitwise NOT): " + (~bit1));          // -6
        System.out.println("5 << 1 (Left Shift): " + (bit1 << 1));   // 10
        System.out.println("5 >> 1 (Right Shift): " + (bit1 >> 1));  // 2
    }
}
