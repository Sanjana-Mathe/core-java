/* 5. Delete a File */

import java.io.File;

public class DeleteFile {
    public static void main(String[] args) {
        File f = new File("myfile.txt");

        if (f.delete()) {
            System.out.println("File deleted: " + f.getName());
        } 
        
        else {
            System.out.println("File deletion failed");
        }
    }
}
