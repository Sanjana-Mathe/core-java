import java.util.*;

// Enum for Assignment 4
enum Attendance {
    PRESENT, ABSENT, LEAVE
}

public class SetAssignmentDemo {

    public static void main(String[] args) {

        // ==============================
        // Assignment 1: HashSet
        // ==============================
        System.out.println("---- Assignment 1: HashSet ----");

        HashSet<Integer> rollNumbers = new HashSet<>();

        // Adding roll numbers (with duplicates)
        rollNumbers.add(101);
        rollNumbers.add(102);
        rollNumbers.add(103);
        rollNumbers.add(101); // duplicate
        rollNumbers.add(104);

        // Display roll numbers
        System.out.println("Roll Numbers: " + rollNumbers);

        // Check if roll number exists
        System.out.println("Contains roll no 102? " + rollNumbers.contains(102));

        // Remove a roll number
        rollNumbers.remove(103);
        System.out.println("After removing 103: " + rollNumbers);

        // Total students
        System.out.println("Total Students: " + rollNumbers.size());

        // Clear set
        rollNumbers.clear();
        System.out.println("After clearing: " + rollNumbers);


        // ==============================
        // Assignment 2: LinkedHashSet
        // ==============================
        System.out.println("\n---- Assignment 2: LinkedHashSet ----");

        LinkedHashSet<String> emails = new LinkedHashSet<>();

        // Adding emails
        emails.add("student1@gmail.com");
        emails.add("student2@gmail.com");
        emails.add("student3@gmail.com");
        emails.add("student1@gmail.com"); // duplicate

        // Print emails (in insertion order)
        System.out.println("Emails: " + emails);

        // Remove an email
        emails.remove("student2@gmail.com");
        System.out.println("After removing one email: " + emails);

        // Convert to List
        List<String> emailList = new ArrayList<>(emails);
        System.out.println("Converted List: " + emailList);


        // ==============================
        // Assignment 3: TreeSet
        // ==============================
        System.out.println("\n---- Assignment 3: TreeSet ----");

        TreeSet<Integer> marks = new TreeSet<>();

        // Adding marks
        marks.add(85);
        marks.add(70);
        marks.add(90);
        marks.add(60);
        marks.add(75);

        // Ascending order
        System.out.println("Marks (Ascending): " + marks);

        // Descending order
        System.out.println("Marks (Descending): " + marks.descendingSet());

        // Highest and lowest marks
        System.out.println("Highest Marks: " + marks.last());
        System.out.println("Lowest Marks: " + marks.first());

        // Marks greater than 70
        System.out.println("Marks > 70: " + marks.tailSet(71));

        // Remove lowest mark
        marks.remove(marks.first());
        System.out.println("After removing lowest mark: " + marks);


        // ==============================
        // Assignment 4: EnumSet
        // ==============================
        System.out.println("\n---- Assignment 4: EnumSet ----");

        // Create EnumSet with PRESENT and ABSENT
        EnumSet<Attendance> attendanceSet =
                EnumSet.of(Attendance.PRESENT, Attendance.ABSENT);

        System.out.println("Attendance Set: " + attendanceSet);

        // Add LEAVE
        attendanceSet.add(Attendance.LEAVE);
        System.out.println("After adding LEAVE: " + attendanceSet);

        // Check if ABSENT is present
        System.out.println("Is ABSENT present? " +
                attendanceSet.contains(Attendance.ABSENT));

        // Remove LEAVE
        attendanceSet.remove(Attendance.LEAVE);
        System.out.println("After removing LEAVE: " + attendanceSet);
    }
}
