
/* inside of main class */

public class class_01 {
    // class
   static class Car 
    {
        String brand;
        int year;
       
        void displayInfo() {
            System.out.println("Brand: " + brand);
            System.out.println("Year: " + year);
        }
    }
    
    // Main method
    public static void main(String[] args) {
        //  object 
        Car car1 = new Car();
        car1.brand = "Toyota";
        car1.year = 2020;

        Car car2 = new Car();
        car2.brand = "Defender";
        car2.year = 2025;
       
        car1.displayInfo();

        System.out.println();
        
        car2.displayInfo();
    }
}
