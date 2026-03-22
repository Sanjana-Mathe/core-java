// 3D Array

public class arr_04 {
    public static void main(String[] args) {
        int[][][] cube = {
            { {1, 2}, {3, 4} },
            { {5, 6}, {7, 8} }
        };

        System.out.println("3D Array Elements:");
        for (int i = 0; i < cube.length; i++)
         {
            for (int j = 0; j < cube[i].length; j++) 
            {
                for (int k = 0; k < cube[i][j].length; k++) 
                {
                    System.out.print(cube[i][j][k] + " ");
                }
                System.out.println();
            }
            System.out.println("---");
        }
    }
}


