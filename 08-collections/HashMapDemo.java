/**
 * W3Schools Java Tutorial: Java HashMap
 * A HashMap stores items in "key/value" pairs, and you can access them by an index of another type (e.g. a String).
 * One object is used as a key (index) to another object (value).
 */

import java.util.HashMap;

public class HashMapDemo {
    public static void main(String[] args) {
        // 1. Create a HashMap object called capitalCities (Key: String, Value: String)
        HashMap<String, String> capitalCities = new HashMap<String, String>();

        // 2. Add Keys and Values (put())
        capitalCities.put("England", "London");
        capitalCities.put("Germany", "Berlin");
        capitalCities.put("Norway", "Oslo");
        capitalCities.put("USA", "Washington DC");
        System.out.println("HashMap: " + capitalCities);

        // 3. Access an Item (get())
        System.out.println("Capital of England: " + capitalCities.get("England"));

        // 4. Remove an Item (remove())
        capitalCities.remove("England");
        System.out.println("After removing England: " + capitalCities);

        // 5. HashMap Size (size())
        System.out.println("HashMap size: " + capitalCities.size());

        // 6. Loop through a HashMap
        // Print keys (keySet())
        System.out.println("\n--- Keys ---");
        for (String i : capitalCities.keySet()) {
            System.out.println(i);
        }

        // Print values (values())
        System.out.println("\n--- Values ---");
        for (String i : capitalCities.values()) {
            System.out.println(i);
        }

        // Print keys and values
        System.out.println("\n--- Key/Value Pairs ---");
        for (String i : capitalCities.keySet()) {
            System.out.println("Key: " + i + " | Value: " + capitalCities.get(i));
        }

        // 7. HashMap with other types (e.g., String key, Integer value)
        HashMap<String, Integer> people = new HashMap<String, Integer>();
        people.put("John", 32);
        people.put("Steve", 30);
        people.put("Angie", 33);
        System.out.println("\nPeople ages: " + people);

        // 8. Clear HashMap (clear())
        capitalCities.clear();
        System.out.println("After clear(): " + capitalCities);
    }
}
