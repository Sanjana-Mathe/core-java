import java.util.Scanner;

// break = exit the loop
// continue = skip the iterator

public class break_01 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number : ");
        int n = sc.nextInt();

        int i;
        for(i=0 ; i<=n ; i++)
        {
            if(i == 7)
            {
                break;
            }
            System.out.println(i);
        }
    }
}
