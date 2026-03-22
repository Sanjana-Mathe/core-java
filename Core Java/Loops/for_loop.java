

import java.util.Scanner;

public class for_loop {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter number : ");
        int n = sc.nextInt();

        int i, sum=0;


        for(i=0 ; i<=n ; i++)
        {
            System.out.print(" "+i);
            sum += i;
        }
        System.out.println("sum = "+sum);

    }
}

