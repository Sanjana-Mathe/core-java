// input array

import java.util.*;
public class arr_05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array : ");
        int size = sc.nextInt();

        int[] arr = new int[size];

        for(int i=0 ; i<size ; i++)
        {
            System.out.print("Array element "+ i + " : ");
            arr[i] = sc.nextInt();
        }
        
        for(int i=0 ; i<size ; i++)
        {
            System.out.print(" "+arr[i]);
        }
    }
}

/*
1. Sum of array indexing 
arr[] = {100,200,35,47,50}; 

2. Factorial 
arr[] = {4, 5, 10, 30, 2};


3. Print reverse array 
arr[] = {100,200,35,47,50}; 

4. Print only even numbers
arr[] = {2, 90, 6, 7,8,14,15,17,19,28};



5. discount on each products
shop[] = {10000, 12000, 15000, 100000, 150000};
discount = 25% off
*/
