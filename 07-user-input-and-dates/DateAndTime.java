/**
 * W3Schools Java Tutorial: Java Date and Time
 * Java does not have a built-in Date class, but we can import the java.time package to work with the date and time API.
 * The package includes many date and time classes:
 * - LocalDate: Represents a date (year, month, day (yyyy-MM-dd))
 * - LocalTime: Represents a time (hour, minute, second and nanoseconds (HH-mm-ss-ns))
 * - LocalDateTime: Represents both a date and a time (yyyy-MM-dd-HH-mm-ss-ns)
 * - DateTimeFormatter: Formatter for displaying and parsing date-time objects
 */

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DateAndTime {
    public static void main(String[] args) {
        // 1. Display Current Date (LocalDate)
        LocalDate myDate = LocalDate.now();
        System.out.println("Current Date: " + myDate);

        // 2. Display Current Time (LocalTime)
        LocalTime myTime = LocalTime.now();
        System.out.println("Current Time: " + myTime);

        // 3. Display Current Date and Time (LocalDateTime)
        LocalDateTime myDateTime = LocalDateTime.now();
        System.out.println("Current Date and Time (Unformatted): " + myDateTime);

        // 4. Formatting Date and Time (DateTimeFormatter)
        // Format 1: dd-MM-yyyy HH:mm:ss
        DateTimeFormatter myFormatObj1 = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        String formattedDate1 = myDateTime.format(myFormatObj1);
        System.out.println("Formatted (dd-MM-yyyy HH:mm:ss): " + formattedDate1);

        // Format 2: yyyy-MM-dd
        DateTimeFormatter myFormatObj2 = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        System.out.println("Formatted (yyyy-MM-dd): " + myDateTime.format(myFormatObj2));

        // Format 3: dd/MM/yyyy
        DateTimeFormatter myFormatObj3 = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        System.out.println("Formatted (dd/MM/yyyy): " + myDateTime.format(myFormatObj3));

        // Format 4: E, MMM dd yyyy
        DateTimeFormatter myFormatObj4 = DateTimeFormatter.ofPattern("E, MMM dd yyyy");
        System.out.println("Formatted (E, MMM dd yyyy): " + myDateTime.format(myFormatObj4));
    }
}
