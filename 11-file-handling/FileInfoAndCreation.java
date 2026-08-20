/**
 * W3Schools Java Tutorial: Java Files and File Creation
 * File handling is an important part of any Java application.
 * The File class from the java.io package allows us to work with different formats of files.
 *
 * File Class Useful Methods:
 * - canRead(): Tests whether the file is readable or not
 * - canWrite(): Tests whether the file is writable or not
 * - createNewFile(): Creates an empty file
 * - delete(): Deletes a file
 * - exists(): Tests whether the file exists
 * - getName(): Returns the name of the file
 * - getAbsolutePath(): Returns the absolute pathname of the file
 * - length(): Returns the size of the file in bytes
 * - list(): Returns an array of the files in the directory
 * - mkdir(): Creates a directory
 */

import java.io.File;
import java.io.IOException;

public class FileInfoAndCreation {
    public static void main(String[] args) {
        try {
            // Create a File object
            File myObj = new File("sample_w3schools.txt");

            // createNewFile() creates a file if it doesn't already exist
            if (myObj.createNewFile()) {
                System.out.println("File created successfully: " + myObj.getName());
            } else {
                System.out.println("File already exists.");
            }

            // Get File Information
            if (myObj.exists()) {
                System.out.println("\n--- File Information ---");
                System.out.println("File name: " + myObj.getName());
                System.out.println("Absolute path: " + myObj.getAbsolutePath());
                System.out.println("Writeable: " + myObj.canWrite());
                System.out.println("Readable: " + myObj.canRead());
                System.out.println("File size in bytes: " + myObj.length());
            }
        } catch (IOException e) {
            System.out.println("An error occurred during file creation: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
