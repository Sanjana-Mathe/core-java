import java.util.Scanner;

public class while_loop {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);

       System.out.print("Enter number : ");
       int n = sc.nextInt();

       int i = 0, sum=0;

        while(i <= n)
        {
            System.out.println(i);
            sum += i;
            i++;
        }
        System.out.println("sum = "+sum);
    }
}
