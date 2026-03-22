




// input and output (I/O) are handled using classes from the java.io package 
// (for traditional I/O) and java.util (for console input using Scanner).


// import java.util.Scanner;

// public class in_out {
    

//     public static void main(String[] args) {
//         //  Create Scanner object for reading input
//         Scanner sc = new Scanner(System.in);

//         //  Prompt the user and read input
//         System.out.print("Enter your name: ");
//         String name = sc.nextLine();    // Read a full line (String)

//         System.out.print("Enter your age: ");
//         int age = sc.nextInt(); // Read an integer
        

//         // output
//         System.out.println("Hello, " + name + "! You are " + age + " years old.");


//         //  Close scanner to avoid memory leak (Closes the input stream to free resources.)
//         sc.close();
//     }
// }


// * = all

import java.util.Scanner;

public class in_out {
    

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter name : ");
        String name = sc.next();

        System.out.println("Enter age : ");
        int age = sc.nextInt();

        System.out.println("Enter height : ");
        double h = sc.nextDouble();

        System.out.println("Name = "+name);
        System.out.println("age = "+age);
        System.out.println("height = "+h);


    }
}
