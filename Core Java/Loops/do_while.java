import java.util.Scanner;

public class do_while {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number : ");
        int n = sc.nextInt();

        int i = 1;

        do
        {
            System.out.println(i);
            i++;
        }
        while(i <= n);
    }
}



/*
1. Sum of n number 
2. Table as a user n
3. reverse number 
4. Sum of only even numbers 

*/