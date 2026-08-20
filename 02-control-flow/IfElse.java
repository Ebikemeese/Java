/**
 * W3Schools Java Tutorial: Java If...Else and Ternary Operator
 */
public class IfElse {
    public static void main(String[] args) {
        int time = 22;

        // 1. If statement
        if (20 > 18) {
            System.out.println("20 is greater than 18");
        }

        // 2. If...Else statement
        if (time < 18) {
            System.out.println("Good day.");
        } else {
            System.out.println("Good evening.");
        }

        // 3. Else If statement
        int hour = 14;
        if (hour < 10) {
            System.out.println("Good morning.");
        } else if (hour < 20) {
            System.out.println("Good day.");
        } else {
            System.out.println("Good evening.");
        }

        // 4. Short Hand If...Else (Ternary Operator)
        // variable = (condition) ? expressionTrue : expressionFalse;
        int checkTime = 20;
        String result = (checkTime < 18) ? "Good day." : "Good evening.";
        System.out.println("Ternary Result: " + result);

        // 5. Real-Life Examples: Positive, Negative or Zero & Even or Odd
        int myNum = 10;
        if (myNum > 0) {
            System.out.println("The value is a positive number.");
        } else if (myNum < 0) {
            System.out.println("The value is a negative number.");
        } else {
            System.out.println("The value is 0.");
        }

        // Even or Odd
        int checkNum = 5;
        if (checkNum % 2 == 0) {
            System.out.println(checkNum + " is even");
        } else {
            System.out.println(checkNum + " is odd");
        }
    }
}
