/**
 * W3Schools Java Tutorial: Java Packages and API
 * A package in Java is used to group related classes. Think of it as a folder in a file directory.
 * Packages avoid name conflicts and provide access control.
 *
 * Two categories:
 * 1. Built-in Packages (packages from the Java API like java.util, java.io, java.net)
 * 2. User-defined Packages (packages created by you)
 */

import java.util.ArrayList;
import java.util.Random;

public class PackagesAndApi {
    public static void main(String[] args) {
        System.out.println("--- Built-in Packages Demo ---");

        // Using java.util.ArrayList from API
        ArrayList<String> list = new ArrayList<>();
        list.add("Java API Package");
        list.add("java.util.*");
        System.out.println("ArrayList from java.util: " + list);

        // Using java.util.Random from API
        Random random = new Random();
        int randomInt = random.nextInt(100);
        System.out.println("Random integer (0-99): " + randomInt);

        System.out.println("\nTo create a user-defined package, use the keyword 'package package_name;' at the top of the file.");
    }
}
