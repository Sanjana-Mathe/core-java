/*  throw - throws */

public class Main {

    static void checkMarks(int marks) throws Exception {
        if (marks < 0 || marks > 100) {
            throw new Exception("Marks must be between 0 and 100");
        }
        else{
            System.out.println("Marks are valid");
        }
    }

    public static void main(String[] args) {
        try {
            checkMarks(12);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}

