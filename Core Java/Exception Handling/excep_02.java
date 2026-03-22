public class excep_02 {
    public static void main(String[] args) {

    
        try {
            int arr[] = {1, 2, 3};
            System.out.println(arr[5]);
        }
         
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index error ");
        } 
        
        catch (Exception e) {
            System.out.println("General exception");
        }
    }
}
