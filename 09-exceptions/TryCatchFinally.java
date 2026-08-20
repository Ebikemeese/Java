/**
 * W3Schools Java Tutorial: Java Exceptions (Try...Catch and Finally)
 * When executing Java code, different errors can occur: coding errors made by the programmer, errors due to wrong input, or other unforeseeable things.
 * When an error occurs, Java will normally stop and generate an error message (throw an exception).
 */
public class TryCatchFinally {
    public static void main(String[] args) {
        // 1. Try and Catch
        // The try statement allows you to define a block of code to be tested for errors while it is being executed.
        // The catch statement allows you to define a block of code to be executed, if an error occurs in the try block.
        try {
            int[] myNumbers = {1, 2, 3};
            System.out.println(myNumbers[10]); // Error: ArrayIndexOutOfBoundsException
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Catch block: Something went wrong -> " + e.getMessage());
        }

        // 2. Finally block
        // The finally statement lets you execute code, after try...catch, regardless of the result.
        System.out.println("\n--- Finally block demo ---");
        try {
            int result = 10 / 2;
            System.out.println("Division result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero!");
        } finally {
            System.out.println("The 'try catch' is finished. (Finally block always executes)");
        }

        // 3. Catching Multiple Exceptions
        System.out.println("\n--- Multiple Catch Blocks ---");
        try {
            String text = null;
            System.out.println(text.length()); // NullPointerException
        } catch (NullPointerException e) {
            System.out.println("Caught NullPointerException: Cannot call methods on null!");
        } catch (Exception e) {
            System.out.println("Caught generic Exception: " + e.getMessage());
        }
    }
}
