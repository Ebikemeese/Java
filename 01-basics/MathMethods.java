/**
 * W3Schools Java Tutorial: Java Math
 * The Java Math class has many methods that allow you to perform mathematical tasks on numbers.
 */
public class MathMethods {
    public static void main(String[] args) {
        // 1. Math.max(x, y) - Find highest value of x and y
        System.out.println("Math.max(5, 10): " + Math.max(5, 10)); // 10

        // 2. Math.min(x, y) - Find lowest value of x and y
        System.out.println("Math.min(5, 10): " + Math.min(5, 10)); // 5

        // 3. Math.sqrt(x) - Returns square root of x
        System.out.println("Math.sqrt(64): " + Math.sqrt(64)); // 8.0

        // 4. Math.abs(x) - Returns absolute (positive) value of x
        System.out.println("Math.abs(-4.7): " + Math.abs(-4.7)); // 4.7

        // 5. Math.random() - Returns random number between 0.0 (inclusive) and 1.0 (exclusive)
        double randomDouble = Math.random();
        System.out.println("Math.random(): " + randomDouble);

        // Random integer between 0 and 100 (inclusive)
        int randomNum = (int) (Math.random() * 101); // 0 to 100
        System.out.println("Random integer (0 to 100): " + randomNum);

        // 6. Other Useful Math Methods
        System.out.println("Math.pow(2, 3) (2 to the power 3): " + Math.pow(2, 3)); // 8.0
        System.out.println("Math.round(4.6): " + Math.round(4.6));                 // 5
        System.out.println("Math.ceil(4.2): " + Math.ceil(4.2));                   // 5.0
        System.out.println("Math.floor(4.8): " + Math.floor(4.8));                 // 4.0
        System.out.println("Math.PI constant: " + Math.PI);
        System.out.println("Math.E constant: " + Math.E);
    }
}
