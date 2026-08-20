/**
 * W3Schools Java Tutorial: Java HashSet
 * A HashSet is a collection of items where every item is UNIQUE, and it is found in the java.util package.
 */

import java.util.HashSet;

public class HashSetDemo {
    public static void main(String[] args) {
        // 1. Create a HashSet object
        HashSet<String> cars = new HashSet<String>();

        // 2. Add items (add())
        cars.add("Volvo");
        cars.add("BMW");
        cars.add("Ford");
        cars.add("BMW"); // Duplicate! Will be ignored
        cars.add("Mazda");
        System.out.println("HashSet (no duplicates): " + cars);

        // 3. Check if an item exists (contains())
        System.out.println("Contains 'Mazda'? " + cars.contains("Mazda")); // true
        System.out.println("Contains 'Toyota'? " + cars.contains("Toyota")); // false

        // 4. Remove an item (remove())
        cars.remove("Volvo");
        System.out.println("After removing Volvo: " + cars);

        // 5. HashSet Size (size())
        System.out.println("HashSet size: " + cars.size());

        // 6. Loop Through a HashSet
        System.out.println("\n--- Loop through HashSet ---");
        for (String car : cars) {
            System.out.println(car);
        }

        // 7. Real-Life Example: Finding which numbers between 1 and 10 exist in a set
        HashSet<Integer> numbers = new HashSet<Integer>();
        numbers.add(4);
        numbers.add(7);
        numbers.add(8);

        System.out.println("\n--- Check numbers in set (1 to 10) ---");
        for (int i = 1; i <= 10; i++) {
            if (numbers.contains(i)) {
                System.out.println(i + " was found in the set.");
            } else {
                System.out.println(i + " was not found in the set.");
            }
        }
    }
}
