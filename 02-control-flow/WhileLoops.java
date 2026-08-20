/**
 * W3Schools Java Tutorial: Java While and Do/While Loops
 * Loops can execute a block of code as long as a specified condition is reached.
 */
public class WhileLoops {
    public static void main(String[] args) {
        // 1. While Loop
        // Syntax: while (condition) { code block }
        System.out.println("--- 1. While Loop ---");
        int i = 0;
        while (i < 5) {
            System.out.println("i = " + i);
            i++;
        }

        // 2. Do/While Loop
        // The do/while loop is a variant of the while loop.
        // This loop will execute the code block once, before checking if the condition is true.
        System.out.println("\n--- 2. Do/While Loop ---");
        int j = 0;
        do {
            System.out.println("j = " + j);
            j++;
        } while (j < 5);

        // 3. Real-Life Example: Countdown Timer
        System.out.println("\n--- 3. Countdown Example ---");
        int countdown = 3;
        while (countdown > 0) {
            System.out.println(countdown);
            countdown--;
        }
        System.out.println("Happy New Year!!");

        // 4. Real-Life Example: Dice Roll until a 6 is rolled
        System.out.println("\n--- 4. Dice Roll Simulation ---");
        int dice = 1;
        while (dice <= 6) {
            if (dice < 6) {
                System.out.println("Rolled: " + dice + " (No Yatzy)");
            } else {
                System.out.println("Rolled: " + dice + " (Yatzy!)");
            }
            dice++;
        }
    }
}
