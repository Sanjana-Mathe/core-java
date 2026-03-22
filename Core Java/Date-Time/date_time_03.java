import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class date_time_03 {
    public static void main(String[] args) {
        // Get the current date and time
        LocalDateTime a = LocalDateTime.now();
        
        System.out.println(a);
        // Define a custom date and time format
        DateTimeFormatter z = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        
        // Format the current date and time
        String c = a.format(z);
        
        // Print the formatted date and time
        System.out.println("Formatted Date and Time: " + c);
    }
}
