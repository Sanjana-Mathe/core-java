/* 4. Append Data to File */

import java.io.FileWriter;
import java.io.IOException;

public class AppendFile {
    public static void main(String[] args) {
        try {
            FileWriter fw = new FileWriter("myfile.txt", true); // true = append mode
            fw.write("\nThis is new appended text!");
            fw.close();
            System.out.println("Data appended successfully!");
        } 
        
        catch (IOException e) {
            System.out.println("Error while appending");
        }
    }
}
