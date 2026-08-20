/**
 * W3Schools Java Tutorial: Java Delete Files and Folders
 * To delete a file in Java, use the delete() method of the File class.
 */

import java.io.File;

public class DeleteFile {
    public static void main(String[] args) {
        File myObj = new File("sample_w3schools.txt");

        if (myObj.delete()) {
            System.out.println("Deleted the file: " + myObj.getName());
        } else {
            System.out.println("Failed to delete the file (File may not exist).");
        }

        // Deleting a directory (folder must be empty to be deleted)
        File myFolder = new File("temp_sample_dir");
        myFolder.mkdir(); // create temporary folder
        System.out.println("Temporary folder created: " + myFolder.exists());

        if (myFolder.delete()) {
            System.out.println("Deleted folder: " + myFolder.getName());
        } else {
            System.out.println("Failed to delete the folder.");
        }
    }
}
