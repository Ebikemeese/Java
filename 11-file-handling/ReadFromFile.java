/**
 * W3Schools Java Tutorial: Java Read Files
 * In Java, you can use the Scanner class to read the contents of text files.
 */

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ReadFromFile {
    public static void main(String[] args) {
        try {
            File myObj = new File("sample_w3schools.txt");
            Scanner myReader = new Scanner(myObj);

            System.out.println("--- Reading File Contents ('sample_w3schools.txt') ---");
            int lineNumber = 1;
            while (myReader.hasNextLine()) {
                String data = myReader.nextLine();
                System.out.println("[Line " + lineNumber + "]: " + data);
                lineNumber++;
            }
            myReader.close();
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred: File not found.");
            System.out.println("Run 'WriteToFile.java' first to create and write content to the file.");
        }
    }
}
