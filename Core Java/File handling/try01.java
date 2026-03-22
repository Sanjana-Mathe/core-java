public class try01 {
    public static void main(String[] args) {
        System.out.println("Your program starts...");

        try {
            int n = 11 / 0 ;
            
        } 
        catch (Exception e) {
            System.out.println("Error : "+e);
        }
        
        System.out.println("Program ends..");
    }
}
