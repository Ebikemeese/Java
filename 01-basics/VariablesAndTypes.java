/**
 * W3Schools Java Tutorial: Java Variables & Data Types
 */
public class VariablesAndTypes {
    public static void main(String[] args) {
        // --- 1. Variables and Types Declaration ---
        String name = "John";          // String stores text
        int myNum = 15;                // int stores whole numbers
        float myFloatNum = 5.99f;      // float stores fractional numbers (end with f)
        double myDoubleNum = 19.99d;   // double stores fractional numbers (end with d)
        char myLetter = 'D';           // char stores single characters in single quotes
        boolean myBool = true;         // boolean stores true or false

        System.out.println("Name: " + name);
        System.out.println("Integer: " + myNum);
        System.out.println("Float: " + myFloatNum);
        System.out.println("Double: " + myDoubleNum);
        System.out.println("Character: " + myLetter);
        System.out.println("Boolean: " + myBool);

        // --- 2. Final Variables (Constants) ---
        final int MAX_SCORE = 100;
        final double PI = 3.14159265359;
        System.out.println("Constant MAX_SCORE: " + MAX_SCORE + ", PI: " + PI);
        // MAX_SCORE = 120; // Error: cannot assign a value to a final variable

        // --- 3. Declare Multiple Variables ---
        int x = 5, y = 6, z = 50;
        System.out.println("x + y + z = " + (x + y + z));

        int a, b, c;
        a = b = c = 50; // One value to multiple variables
        System.out.println("a + b + c = " + (a + b + c));

        // --- 4. Primitive Numeric Types and Ranges ---
        byte myByte = 100;                  // 1 byte (-128 to 127)
        short myShort = 5000;               // 2 bytes (-32768 to 32767)
        long myLong = 15000000000L;         // 8 bytes (ends with L)
        float scientificFloat = 35e3f;      // 35000.0
        double scientificDouble = 12E4d;    // 120000.0

        System.out.println("byte: " + myByte + ", short: " + myShort + ", long: " + myLong);
        System.out.println("Scientific notation: " + scientificFloat + ", " + scientificDouble);

        // ASCII values with char
        char myVar1 = 65, myVar2 = 66, myVar3 = 67; // 'A', 'B', 'C'
        System.out.println("ASCII Chars: " + myVar1 + myVar2 + myVar3);

        // --- 5. Java 10+ Local Variable Type Inference (var) ---
        var inferredInt = 42;
        var inferredString = "Java Type Inference";
        System.out.println("Inferred int: " + inferredInt + ", Inferred string: " + inferredString);
    }
}
