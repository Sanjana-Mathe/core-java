public class excep_01 {
    public static void main(String[] args) {
        System.out.println("Starting ... ");
        

        try {
            int a = 10 / 0;
            System.out.println(a);
        } 

        catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero");
        }


        System.out.println("Finish !");
    }
}












/*
try {
            int a = 10 / 0;
            System.out.println(a);
        } 
catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero");
        }
*/
