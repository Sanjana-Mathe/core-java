
import java.util.Scanner;

public class calc {
    public static void main(String[] args) {
        // area of circle = 3.14 * r * r

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter radius : ");
        int r = sc.nextInt();

        double area = 3.14 * r * r;

        System.out.println("area = "+area);
    }
}
