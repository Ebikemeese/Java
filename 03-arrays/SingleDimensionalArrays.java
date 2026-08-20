/**
 * W3Schools Java Tutorial: Java Arrays
 * Arrays are used to store multiple values in a single variable, instead of declaring separate variables for each value.
 */
public class SingleDimensionalArrays {
    public static void main(String[] args) {
        // 1. Declare and initialize an array of Strings
        String[] cars = {"Volvo", "BMW", "Ford", "Mazda"};

        // Access the elements of an array
        System.out.println("First car: " + cars[0]); // Volvo

        // Change an array element
        cars[0] = "Opel";
        System.out.println("Modified first car: " + cars[0]); // Opel

        // Array length
        System.out.println("Array length: " + cars.length); // 4

        // 2. Loop Through an Array with a standard for loop
        System.out.println("\n--- Loop using standard for loop ---");
        for (int i = 0; i < cars.length; i++) {
            System.out.println("Car at index " + i + ": " + cars[i]);
        }

        // 3. Loop Through an Array with For-Each loop
        System.out.println("\n--- Loop using For-Each loop ---");
        for (String car : cars) {
            System.out.println(car);
        }

        // 4. Real-Life Example: Calculate Average and Find Lowest Age
        int[] ages = {20, 22, 18, 35, 48, 26, 87, 70};
        float sum = 0;
        int lowestAge = ages[0];

        for (int age : ages) {
            sum += age;
            if (age < lowestAge) {
                lowestAge = age;
            }
        }

        float avg = sum / ages.length;
        System.out.println("\n--- Real-Life Array Calculations ---");
        System.out.println("Average age: " + avg);
        System.out.println("Lowest age: " + lowestAge);

        // 5. Alternate way to instantiate an array with fixed size
        int[] numbers = new int[5]; // Array of size 5 (defaults to 0)
        numbers[0] = 10;
        numbers[1] = 20;
        System.out.println("Allocated array numbers[0]: " + numbers[0] + ", numbers[2]: " + numbers[2]);
    }
}
