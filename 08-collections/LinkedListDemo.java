/**
 * W3Schools Java Tutorial: Java LinkedList
 * The LinkedList class is almost identical to the ArrayList.
 *
 * ArrayList vs. LinkedList:
 * - ArrayList has a regular array inside it. When an element is added, it is placed into the array.
 *   If the array is not big enough, a new, larger array is created and old elements are copied.
 * - LinkedList stores its items in "containers." The list has a link to the first container and each container has a link to the next.
 * Use ArrayList when: frequently searching/accessing items by index.
 * Use LinkedList when: frequently adding/removing items from the beginning or middle.
 */

import java.util.LinkedList;

public class LinkedListDemo {
    public static void main(String[] args) {
        // Create a LinkedList
        LinkedList<String> cars = new LinkedList<String>();

        cars.add("Volvo");
        cars.add("BMW");
        cars.add("Ford");
        cars.add("Mazda");
        System.out.println("LinkedList: " + cars);

        // 1. addFirst() - Adds an item to the beginning of the list
        cars.addFirst("Mercedes");
        System.out.println("After addFirst('Mercedes'): " + cars);

        // 2. addLast() - Adds an item to the end of the list
        cars.addLast("Toyota");
        System.out.println("After addLast('Toyota'): " + cars);

        // 3. getFirst() and getLast()
        System.out.println("First element: " + cars.getFirst());
        System.out.println("Last element: " + cars.getLast());

        // 4. removeFirst() - Remove an item from the beginning
        cars.removeFirst();
        System.out.println("After removeFirst(): " + cars);

        // 5. removeLast() - Remove an item from the end
        cars.removeLast();
        System.out.println("After removeLast(): " + cars);
    }
}
