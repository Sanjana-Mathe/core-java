/*
2. Writing to a File

*/

import java.io.FileWriter;
import java.io.IOException;

public class WriteFile {
    public static void main(String[] args) {
        try {
            FileWriter fw = new FileWriter("myfile.txt");
            
            fw.write("Hello, This is Java File Handling!");
            fw.close();
            System.out.println("Successfully wrote to file");
        } 
        
        catch (IOException e) {
            System.out.println("Error while writing");
        }
    }
}
