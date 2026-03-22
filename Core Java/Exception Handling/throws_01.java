import java.io.*;

public class throws_01 {

    static void test() throws IOException, ArithmeticException {
        int a = 10 / 0;
        System.out.println("a = "+a);
       
    }

    public static void main(String[] args) {
        try {
            test();
        } 
        
        catch (IOException e) {
            System.out.println("IO Exception handled");
        } 
        
        catch (ArithmeticException e) {
            System.out.println("Arithmetic Exception handled");
        }
    }
}
