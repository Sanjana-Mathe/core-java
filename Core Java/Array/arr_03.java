/*
🔹 2. What is a Multi-Dimensional Array?

A multi-dimensional array is an array of arrays.

Most commonly used: 2D arrays (like a matrix or table).

Can also be 3D, 4D… (rarely used in practice).
*/

public class arr_03 {
    public static void main(String[] args) {
        int[][] arr = {{1,2,3}, {4,5,6}, {7,8,9}};

        
        for(int i=0 ; i<arr.length ; i++)  // i = 3
        {
            for(int j=0 ; j<arr[i].length ; j++)  // i = per element
            {
                System.out.print(" "+ arr[i][j]);
            }
        }

    }
}
