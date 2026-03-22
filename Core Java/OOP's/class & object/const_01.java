//  default constructor
class Car {

    // constructor
    Car() {
        System.out.println("Default constructor called!");
    }

    // function
    void display() {
        System.out.println("Normal method.");
    }
}

public class const_01 {
    public static void main(String[] args) {
       
        Car myCar = new Car();  
        myCar.display();
    }
}
