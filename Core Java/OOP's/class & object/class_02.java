/*  
outside of main class

(no static)

 Why No static?
When you declare a class inside another class as static, 
it means it doesn't need an instance of the outer class to be used.

*/

class Car {
    
    String brand;
    int year;


    void displayInfo() {
        System.out.println("Brand: " + brand);
        System.out.println("Year: " + year);
    }
}

// Main class 
public class class_02 {
    public static void main(String[] args) {
        
        // object 

        Car car1 = new Car();
        car1.brand = "Toyota";
        car1.year = 2020;

        car1.displayInfo();

        System.out.println();

        Car car2 = new Car();
        car2.brand = "BMW";
        car2.year = 2025;

        car2.displayInfo();

      
        

        
    }
}




/* assignment :

1.student data : name , age , rollno as a user in inide function

*/