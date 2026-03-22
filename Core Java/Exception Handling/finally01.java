public class finally01 {
    public static void main(String[] args) {
        try {
            int x = 10 / 0;
            System.out.println(x);
        } 

        catch (Exception e) {
            System.out.println("Error occurred");
        } 
        
        finally {
            System.out.println("Finally block always executes");
        }
    }
}
