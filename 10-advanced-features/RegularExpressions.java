/**
 * W3Schools Java Tutorial: Java Regular Expressions (RegEx)
 * A regular expression is a sequence of characters that forms a search pattern.
 * When you search for data in a text, you can use this search pattern to describe what you are searching for.
 *
 * Java RegEx classes (in java.util.regex):
 * - Pattern Class: Defines a pattern (to be used in a search)
 * - Matcher Class: Used to search for the pattern
 * - PatternSyntaxException Class: Indicates syntax error in a regex pattern
 */

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegularExpressions {
    public static void main(String[] args) {
        // 1. Basic Search with Pattern and Matcher
        // Find whether "w3schools" exists in the text (case-insensitive)
        Pattern pattern = Pattern.compile("w3schools", Pattern.CASE_INSENSITIVE);
        Matcher matcher = pattern.matcher("Visit W3Schools!");
        boolean matchFound = matcher.find();

        if (matchFound) {
            System.out.println("Match found!");
        } else {
            System.out.println("Match not found.");
        }

        // 2. Finding all occurrences of digits in a String (\\d+)
        String text = "Order 123 arrived with 45 items at 99 dollars.";
        Pattern digitPattern = Pattern.compile("\\d+");
        Matcher digitMatcher = digitPattern.matcher(text);

        System.out.println("\n--- Digits found in text ---");
        while (digitMatcher.find()) {
            System.out.println("Found number: " + digitMatcher.group() + " at index [" + digitMatcher.start() + "-" + digitMatcher.end() + "]");
        }

        // 3. Email Validation Example
        String email1 = "user@example.com";
        String email2 = "invalid-email-address";
        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";

        System.out.println("\n--- Email Validation ---");
        System.out.println(email1 + " is valid: " + Pattern.matches(emailRegex, email1));
        System.out.println(email2 + " is valid: " + Pattern.matches(emailRegex, email2));
    }
}
