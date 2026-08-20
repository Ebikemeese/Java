/**
 * W3Schools Java Tutorial: Java Write to Files
 * To write text to a file in Java, we can use the FileWriter class together with its write() method.
 */

import java.io.FileWriter;
import java.io.IOException;

public class WriteToFile {
    public static void main(String[] args) {
        try {
            // Create a FileWriter object for the target file
            FileWriter myWriter = new FileWriter("sample_w3schools.txt");

            // Write content to the file
            myWriter.write("Files in Java might be tricky, but it is fun enough!\n");
            myWriter.write("This content was written using Java FileWriter.\n");
            myWriter.write("Learning Java from W3Schools tutorials.\n");

            // When you are done writing, you should close the file with close() method
            myWriter.close();
            System.out.println("Successfully wrote to the file 'sample_w3schools.txt'.");
        } catch (IOException e) {
            System.out.println("An error occurred while writing to file: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
