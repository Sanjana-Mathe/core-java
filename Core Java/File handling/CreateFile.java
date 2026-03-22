/*
⭐ FILE HANDLING IN JAVA (Full Guide)

File handling in Java allows us to create, read, write, update, and 
delete files using the java.io and java.nio packages.


Why File Handling is Needed?

        Store data permanently

        Read large data from files

        Log information

        Handle user data (reports, records, etc.)
*/



// 1. Creating a File

import java.io.File;

public class CreateFile {
    public static void main(String[] args) {
        try {
            File f = new File("myfile.txt");

            if (f.createNewFile()) {
                System.out.println("File created: " + f.getName());
            } 

            else {
                System.out.println("File already exists");
            }

        } 

        catch (Exception e) {
            System.out.println("Error occurred");
        }
    }
}
