
import java.util.Scanner;

public class switchcase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter n : ");
        int n = sc.nextInt();

        switch (n) {
            case 1:
                System.out.println("Hello");
                break;
            
            case 2:
                System.out.println("Hiii");
                break;

            case 3:
                System.out.println("Java");
                break;

            default:
                System.out.println("Invaild number");
        }
    }
}
