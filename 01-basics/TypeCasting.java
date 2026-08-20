/**
 * W3Schools Java Tutorial: Java Type Casting
 * Type casting is assigning a value of one primitive data type to another type.
 */
public class TypeCasting {
    public static void main(String[] args) {
        // 1. Widening Casting (automatically done by Java)
        // Converting a smaller type to a larger type size:
        // byte -> short -> char -> int -> long -> float -> double
        int myInt = 9;
        double myDouble = myInt; // Automatic casting: int to double

        System.out.println("--- Widening Casting ---");
        System.out.println("Original int value: " + myInt);
        System.out.println("Widened double value: " + myDouble);

        // 2. Narrowing Casting (manually done with parenthesis)
        // Converting a larger type to a smaller type size:
        // double -> float -> long -> int -> char -> short -> byte
        double sourceDouble = 9.78d;
        int narrowedInt = (int) sourceDouble; // Manual casting: double to int

        System.out.println("\n--- Narrowing Casting ---");
        System.out.println("Original double value: " + sourceDouble);
        System.out.println("Narrowed int value: " + narrowedInt); // Truncates decimal, becomes 9

        // 3. Real-Life Example: Calculating Percentage
        int maxScore = 500;
        int userScore = 423;

        // Calculate percentage by casting userScore or maxScore to double/float
        double percentage = (double) userScore / maxScore * 100.0d;
        System.out.println("\n--- Real-Life Example ---");
        System.out.println("User's score: " + userScore + "/" + maxScore);
        System.out.println("User's percentage: " + percentage + "%");
    }
}
