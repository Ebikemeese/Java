/**
 * W3Schools Java Tutorial: Java Strings
 * A String in Java is actually an object, which contains methods that can perform certain operations on strings.
 */
public class Strings {
    public static void main(String[] args) {
        String txt = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        System.out.println("The length of the txt string is: " + txt.length());

        // 1. String Methods
        String sample = "Hello World";
        System.out.println("Uppercase: " + sample.toUpperCase());
        System.out.println("Lowercase: " + sample.toLowerCase());
        System.out.println("Index of 'World': " + sample.indexOf("World"));
        System.out.println("Character at index 0: " + sample.charAt(0));
        System.out.println("Substring from index 6: " + sample.substring(6));
        System.out.println("Replace 'World' with 'Java': " + sample.replace("World", "Java"));
        System.out.println("Contains 'llo': " + sample.contains("llo"));
        System.out.println("Is Empty: " + sample.isEmpty());

        // 2. String Concatenation
        String firstName = "John";
        String lastName = "Doe";
        System.out.println("Using + : " + firstName + " " + lastName);
        System.out.println("Using concat(): " + firstName.concat(" ").concat(lastName));

        // 3. String Equality (equals() vs ==)
        String s1 = "Hello";
        String s2 = "Hello";
        String s3 = new String("Hello");
        System.out.println("s1 == s2 (same literal pool): " + (s1 == s2));           // true
        System.out.println("s1 == s3 (different objects): " + (s1 == s3));          // false
        System.out.println("s1.equals(s3) (comparing content): " + s1.equals(s3));  // true
        System.out.println("s1.equalsIgnoreCase('hello'): " + s1.equalsIgnoreCase("hello")); // true

        // 4. Numbers vs Strings addition
        int x = 10;
        int y = 20;
        System.out.println("10 + 20 (numbers): " + (x + y)); // 30
        String str1 = "10";
        String str2 = "20";
        System.out.println("'10' + '20' (strings): " + (str1 + str2)); // 1020

        // 5. Special Escape Characters
        // \' -> Single quote
        // \" -> Double quote
        // \\ -> Backslash
        // \n -> New Line
        // \r -> Carriage Return
        // \t -> Tab
        // \b -> Backspace
        String quoteText = "We are the so-called \"Vikings\" from the north.";
        String singleQuoteText = "It\'s alright.";
        String backslashText = "The character \\ is called backslash.";
        String tabAndNewline = "Line 1\n\tIndented Line 2";

        System.out.println(quoteText);
        System.out.println(singleQuoteText);
        System.out.println(backslashText);
        System.out.println(tabAndNewline);
    }
}
