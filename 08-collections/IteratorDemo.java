/**
 * W3Schools Java Tutorial: Java Iterator
 * An Iterator is an object that can be used to loop through collections, like ArrayList and HashSet.
 * It is called an "iterator" because "iterating" is the technical term for looping.
 * To use an Iterator, you must import it from the java.util package.
 */

import java.util.ArrayList;
import java.util.Iterator;

public class IteratorDemo {
    public static void main(String[] args) {
        // Make a collection
        ArrayList<String> cars = new ArrayList<String>();
        cars.add("Volvo");
        cars.add("BMW");
        cars.add("Ford");
        cars.add("Mazda");

        // 1. Get the iterator
        Iterator<String> it = cars.iterator();

        // 2. Print the first item using next()
        System.out.println("First item: " + it.next());

        // 3. Loop through a collection using hasNext() and next()
        System.out.println("\n--- Looping using Iterator ---");
        Iterator<String> it2 = cars.iterator();
        while (it2.hasNext()) {
            System.out.println(it2.next());
        }

        // 4. Removing Items from a Collection safely using Iterator
        // (Removing items using a for loop can cause ConcurrentModificationException)
        ArrayList<Integer> numbers = new ArrayList<Integer>();
        numbers.add(12);
        numbers.add(8);
        numbers.add(2);
        numbers.add(23);

        System.out.println("\nOriginal numbers: " + numbers);

        Iterator<Integer> numIt = numbers.iterator();
        while (numIt.hasNext()) {
            Integer i = numIt.next();
            if (i < 10) {
                numIt.remove(); // Safely removes numbers less than 10
            }
        }

        System.out.println("Numbers >= 10 after iterator removal: " + numbers);
    }
}
