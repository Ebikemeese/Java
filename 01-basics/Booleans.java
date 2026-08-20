/**
 * W3Schools Java Tutorial: Java Booleans
 * A boolean type is declared with the boolean keyword and can only take the values true or false.
 */
public class Booleans {
    public static void main(String[] args) {
        // 1. Boolean Values
        boolean isJavaFun = true;
        boolean isFishTasty = false;
        System.out.println("isJavaFun: " + isJavaFun);     // true
        System.out.println("isFishTasty: " + isFishTasty); // false

        // 2. Boolean Expressions
        int x = 10;
        int y = 9;
        System.out.println("x > y: " + (x > y)); // returns true, because 10 is higher than 9
        System.out.println("x == 10: " + (x == 10)); // returns true
        System.out.println("10 == 15: " + (10 == 15)); // returns false

        // 3. Real-Life Example: Voting Eligibility
        int myAge = 25;
        int votingAge = 18;

        if (myAge >= votingAge) {
            System.out.println("Old enough to vote!");
        } else {
            System.out.println("Not old enough to vote.");
        }

        // 4. Real-Life Example: Door Access Code Check
        int doorCode = 1337;
        int enteredCode = 1337;
        boolean isCodeCorrect = (doorCode == enteredCode);
        System.out.println("Door unlocked: " + isCodeCorrect);
    }
}
