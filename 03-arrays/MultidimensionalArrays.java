/**
 * W3Schools Java Tutorial: Java Multidimensional Arrays
 * A multidimensional array is an array of arrays.
 */
public class MultidimensionalArrays {
    public static void main(String[] args) {
        // 1. Declare and initialize a 2D array (matrix)
        // A 2D array with 2 rows and 4 columns
        int[][] myNumbers = { {1, 2, 3, 4}, {5, 6, 7, 8} };

        // Access elements: [row_index][column_index]
        System.out.println("Element at [1][2]: " + myNumbers[1][2]); // 7

        // Change element values
        myNumbers[1][2] = 9;
        System.out.println("Modified element at [1][2]: " + myNumbers[1][2]); // 9

        // 2. Loop through a 2D array with nested for loops
        System.out.println("\n--- Loop through 2D Array with nested for loops ---");
        for (int row = 0; row < myNumbers.length; row++) {
            for (int col = 0; col < myNumbers[row].length; col++) {
                System.out.print(myNumbers[row][col] + " ");
            }
            System.out.println(); // newline after each row
        }

        // 3. Loop through a 2D array with for-each loops
        System.out.println("\n--- Loop through 2D Array with nested for-each loops ---");
        for (int[] row : myNumbers) {
            for (int val : row) {
                System.out.print(val + " ");
            }
            System.out.println();
        }

        // 4. Irregular / Jagged Arrays (rows with different lengths)
        int[][] jagged = {
            {1, 2},
            {3, 4, 5, 6},
            {7, 8, 9}
        };
        System.out.println("\n--- Jagged Array ---");
        for (int r = 0; r < jagged.length; r++) {
            System.out.println("Row " + r + " length: " + jagged[r].length);
        }
    }
}
