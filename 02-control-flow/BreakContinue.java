/**
 * W3Schools Java Tutorial: Java Break and Continue
 */
public class BreakContinue {
    public static void main(String[] args) {
        // 1. Break in a For Loop
        // The break statement jumps out of the loop when i is equal to 4.
        System.out.println("--- 1. Break in For Loop ---");
        for (int i = 0; i < 10; i++) {
            if (i == 4) {
                break;
            }
            System.out.println("i = " + i);
        }

        // 2. Continue in a For Loop
        // The continue statement breaks one iteration (in the loop), if a specified condition occurs,
        // and continues with the next iteration in the loop.
        System.out.println("\n--- 2. Continue in For Loop (skipping 4) ---");
        for (int i = 0; i < 10; i++) {
            if (i == 4) {
                continue;
            }
            System.out.println("i = " + i);
        }

        // 3. Break and Continue in While Loop
        System.out.println("\n--- 3. Break in While Loop ---");
        int a = 0;
        while (a < 10) {
            System.out.println("a = " + a);
            a++;
            if (a == 4) {
                break;
            }
        }

        System.out.println("\n--- 4. Continue in While Loop ---");
        int b = 0;
        while (b < 10) {
            if (b == 4) {
                b++;
                continue;
            }
            System.out.println("b = " + b);
            b++;
        }
    }
}
