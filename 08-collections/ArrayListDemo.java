/**
 * W3Schools Java Tutorial: Java ArrayList
 * The ArrayList class is a resizable array, which can be found in the java.util package.
 * The difference between a built-in array and an ArrayList in Java, is that the size of an array cannot be modified,
 * while elements can be added and removed from an ArrayList whenever you want.
 */

import java.util.ArrayList;
import java.util.Collections; // Import Collections class for sorting

public class ArrayListDemo {
    public static void main(String[] args) {
        // 1. Create an ArrayList of Strings
        ArrayList<String> cars = new ArrayList<String>();

        // 2. Add Elements (add())
        cars.add("Volvo");
        cars.add("BMW");
        cars.add("Ford");
        cars.add("Mazda");
        System.out.println("Initial ArrayList: " + cars);

        // 3. Access an Item (get())
        System.out.println("Item at index 0: " + cars.get(0));

        // 4. Change an Item (set())
        cars.set(0, "Opel");
        System.out.println("After set(0, 'Opel'): " + cars);

        // 5. Remove an Item (remove())
        cars.remove(0);
        System.out.println("After remove(0): " + cars);

        // 6. ArrayList Size (size())
        System.out.println("ArrayList size: " + cars.size());

        // 7. Loop Through an ArrayList with for-each loop
        System.out.println("\n--- Looping through ArrayList ---");
        for (String car : cars) {
            System.out.println(car);
        }

        // 8. Sort an ArrayList (Collections.sort())
        Collections.sort(cars); // Sort alphabetically
        System.out.println("Sorted cars: " + cars);

        // 9. Integer ArrayList (Sorting numbers)
        ArrayList<Integer> myNumbers = new ArrayList<Integer>();
        myNumbers.add(33);
        myNumbers.add(15);
        myNumbers.add(20);
        myNumbers.add(34);
        myNumbers.add(8);
        myNumbers.add(12);

        Collections.sort(myNumbers);
        System.out.println("\nSorted numbers: " + myNumbers);

        // 10. Clear the ArrayList (clear())
        cars.clear();
        System.out.println("After clear(): " + cars);
    }
}
