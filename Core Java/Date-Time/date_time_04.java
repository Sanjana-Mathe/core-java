// Parsing a Date String

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class date_time_04 {
    public static void main(String[] args) {
        String s = "25-03-2025";
        
        // Define a custom date format
        DateTimeFormatter z = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        
        // Parse the date string
        LocalDate date = LocalDate.parse(s, z);
        
        // Print the parsed date
        System.out.println("Parsed Date: " + date);
    }
}
