/* 
🔹1. What is an Array?

An array in Java is a collection of elements of the same data type, stored in a contiguous memory location.

It has a fixed size (once declared, cannot be changed).

Elements are accessed using an index (starting from 0).



// Declaration
int[] arr;          
int arr[];         

// Allocation (memory allocation)
arr = new int[5];   // array of size 5


🔹 2. Why Use Arrays?

✅ To store multiple values in a single variable (instead of declaring many).
✅ Easy access via index.
✅ Useful for loops, sorting, searching, and matrix operations.




🔹 3. Types of Arrays

One-Dimensional Array (1D) – like a list

Multi-Dimensional Array (2D, 3D, …) – like tables/matrices
*/

public class arr_01{
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5};

        int n = arr.length;

        System.out.println("Length = "+n);


        for(int i=0 ; i<n ; i++)
        {
            System.out.print(" "+arr[i]);
        }
    }
}